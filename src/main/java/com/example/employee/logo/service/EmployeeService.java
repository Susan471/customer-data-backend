package com.example.employee.logo.service;

import com.example.employee.logo.dto.EmployeeDTO;
import com.example.employee.logo.entity.Employee;
import com.example.employee.logo.exception.EmployeeNotFoundException;
import com.example.employee.logo.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Data
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    //map data from Employee data to DTO
    public static EmployeeDTO mapToDTO(Employee emp) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(emp.getId());
        dto.setEmpName(emp.getEmpName());
        dto.setEmpCode(emp.getEmpCode());
        dto.setEmpPhoneno(emp.getEmpPhoneno());
        dto.setEmpEmailId(emp.getEmpEmailId());
        dto.setEmpPassword(emp.getEmpPassword());
        return dto;
    }

    // mapping data store in list
    public static List<EmployeeDTO> mapToDTOList(List<Employee> employees) {
        return employees.stream()
                .map(EmployeeService::mapToDTO).toList();
    }

    //store input values
    public static void mapToDTOEmployee(EmployeeDTO dto, Employee emp) {
        emp.setEmpName(dto.getEmpName());
        emp.setEmpCode(dto.getEmpCode());
        emp.setEmpPhoneno(dto.getEmpPhoneno());
        emp.setEmpEmailId(dto.getEmpEmailId());
        emp.setEmpPassword(dto.getEmpPassword());

    }

    // Get All Employees
    public List<EmployeeDTO> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll(Sort.by(Sort.Direction.ASC, "empCode"));
        return mapToDTOList(employees);
    }

    // Get Employee By ID
    public Optional<EmployeeDTO> getEmployeeById(Long id) {
        if (id == null)
            throw new IllegalArgumentException("Employee id is null");

        return employeeRepository.findById(id)
                .map(EmployeeService::mapToDTO);


    }


    // POST :Add new employee
    public Employee addEmployee(EmployeeDTO requestDTO) {


        if (requestDTO.getEmpName() == null || requestDTO.getEmpName().trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty!");
        }

        // Check for duplicate empCode
        if (employeeRepository.existsByEmpCode(requestDTO.getEmpCode())) {
            throw new DataIntegrityViolationException("Employee Code already exists!");
        }

        // Check for duplicate phone
        if (employeeRepository.existsByEmpPhoneno(requestDTO.getEmpPhoneno())) {
            throw new DataIntegrityViolationException("Employee Phone number already exists!");
        }

        // Check for duplicate email
        if (employeeRepository.existsByEmpEmailId(requestDTO.getEmpEmailId())) {
            throw new DataIntegrityViolationException("Employee Email already exists!");
        }


        Employee employee = new Employee();
        mapToDTOEmployee(requestDTO, employee);

        if (requestDTO.getEmpPassword() == null || requestDTO.getEmpPassword().trim().isEmpty()) {
            employee.setEmpPassword("Pass@123");
        }
        employee.setEmpLogo(null);


        Employee saved = employeeRepository.save(employee);
        return saved;


    }


    // Update Employee details
    public Employee updateEmployee(Long id, EmployeeDTO updateEmployee) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee with id " + id + " not found"));

        // Update fields except password if undefined or null
        if (updateEmployee.getEmpName() != null) {
            existing.setEmpName(updateEmployee.getEmpName());
        }
        if (updateEmployee.getEmpCode() != null) {
            existing.setEmpCode(updateEmployee.getEmpCode());
        }
        // Check phone duplicate
        if (updateEmployee.getEmpPhoneno() != null) {
            Optional<Employee> phoneExist = employeeRepository.findByEmpPhoneno(updateEmployee.getEmpPhoneno());
            if (phoneExist.isPresent() && !phoneExist.get().getId().equals(id)) {
                throw new RuntimeException("Phone number already exists for another employee");
            }
            existing.setEmpPhoneno(updateEmployee.getEmpPhoneno());
        }
        // Check email duplicate
        if (updateEmployee.getEmpEmailId() != null) {
            Optional<Employee> emailExist = employeeRepository.findByEmpEmailId(updateEmployee.getEmpEmailId());
            if (emailExist.isPresent() && !emailExist.get().getId().equals(id)) {
                throw new RuntimeException("Email already exists for another employee");
            }
            existing.setEmpEmailId(updateEmployee.getEmpEmailId());
        }


        // Only update password if it is provided
        if (updateEmployee.getEmpPassword() != null) {
            existing.setEmpPassword(updateEmployee.getEmpPassword());
        }

        return employeeRepository.save(existing);
    }


    // Delete Employee
    public void deleteEmployee(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Employee id is null");
        }
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee with id " + id + " not found"));
        employeeRepository.delete(employee);
    }

    // delete employee based on code
    public void deleteEmployeeByEmpCode(String empCode) {
        Employee emp = employeeRepository.findByEmpCode(empCode);

        if (emp == null) {
            throw new EmployeeNotFoundException("Employee not found with empCode: " + empCode);
        }

        employeeRepository.delete(emp);
    }


    // Upload Employee Logo
    @Transactional
    public void uploadLogo(Long id, MultipartFile file) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        try {
            byte[] logoBytes = file.getBytes();
            employee.setEmpLogo(logoBytes);
            employeeRepository.save(employee);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file bytes", e);
        }
    }

    // Retrieve Employee Logo
    public byte[] getEmployeeLogo(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
        return employee.getEmpLogo();
    }

    // login logic

    public Employee login(String empCode, String empPassword) {
        Employee emp = employeeRepository.findByEmpCodeAndEmpPassword(empCode, empPassword);
        return emp;
    }
    //duplicate data checks
    public Optional<Employee> findByEmpEmail(String email) {
        return employeeRepository.findByEmpEmailId(email);
    }

    public Optional<Employee> findByEmpPhone(String phone) {
        return employeeRepository.findByEmpPhoneno(phone);
    }



}
