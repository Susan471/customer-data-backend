package com.example.employee.logo.controller;

import com.example.employee.logo.dto.EmployeeDTO;
import com.example.employee.logo.dto.LoginDto;
import com.example.employee.logo.entity.Employee;
import com.example.employee.logo.exception.EmployeeNotFoundException;
import com.example.employee.logo.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") //html,js connection
public class EmployeeController {

    private final EmployeeService employeeService;

    //Get all employees (includes Base64 logos)
    @GetMapping
    public ResponseEntity<?> getAllEmployees() {
        try {
            List<EmployeeDTO> employees = employeeService.getAllEmployees();
            return ResponseEntity.ok(employees);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Something went wrong while fetching employees");
        }
    }

    //Get employee by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id) {
        try {
            Optional<EmployeeDTO> employee = employeeService.getEmployeeById(id);
            if (employee.isPresent()) {
                return ResponseEntity.ok(employee.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Employee not found with ID: " + id);
            }
        } catch (EmployeeNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unexpected error occurred");
        }
    }

    //Add new employee
    @PostMapping("/addemployees")
    public ResponseEntity<?> addEmployee(@Valid @RequestBody EmployeeDTO requestDTO) {
        try {
            Employee saved = employeeService.addEmployee(requestDTO);
            return ResponseEntity.ok(saved);
        } catch (DataIntegrityViolationException e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginDto loginDto) {
        Employee emp = employeeService.login(
                loginDto.getEmpCode(),
                loginDto.getEmpPassword()
        );

        if (emp != null) {
            Map<String, Object> response = new HashMap<>();
            response.put("Success", true);
            response.put("EmpCode", emp.getEmpCode());
            response.put("EmpName", emp.getEmpName());

            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("Success", false);
            response.put("Message", "Invalid credentials");
            return ResponseEntity.status(401).body(response);
        }


    }

    //Update employee details
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO employee) {

        try {
            Employee updated = employeeService.updateEmployee(id, employee);
            return ResponseEntity.ok(updated);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    //Upload employee logo (BLOB)
    @PutMapping("/{id}/logo")
    public ResponseEntity<?> uploadLogo(@PathVariable Long id, @Valid @RequestParam("file") MultipartFile file) {
        System.out.println("Received file: " + file.getOriginalFilename());
        System.out.println("File size: " + file.getSize());

        try {
            employeeService.uploadLogo(id, file);
            return ResponseEntity.ok("Logo uploaded successfully for employee ID: " + id);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error uploading logo: " + e.getMessage());
        }
    }

    //Retrieve employee logo (as image bytes)
    @GetMapping("/{id}/logo")
    public ResponseEntity<?> getLogo(@PathVariable Long id) {
        try {
            byte[] logo = employeeService.getEmployeeLogo(id);
            if (logo == null || logo.length == 0) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No logo found for employee ID: " + id);
            }
            return ResponseEntity.ok() //ok() or .status(HttpStatus.OK)
                    .header("Content-Type", "image/png")
                    .body(logo);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error retrieving logo: " + e.getMessage());
        }
    }

    //Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        try {
            employeeService.deleteEmployee(id);
            return ResponseEntity.ok("Employee deleted successfully");
        } catch (EmployeeNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while deleting employee: " + e.getMessage());
        }

    }

    //delete employee based on empCode
    @DeleteMapping("/code/{empCode}")
    public ResponseEntity<?> deleteEmployeeByCode(@PathVariable String empCode) {
        try {
            employeeService.deleteEmployeeByEmpCode(empCode);
            return ResponseEntity.ok("Employee deleted successfully using empCode: " + empCode);
        } catch (EmployeeNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while deleting employee: " + e.getMessage());
        }
    }

    @GetMapping("/checkEmpEmail/{email}")
    public ResponseEntity<Boolean> checkEmpEmail(
            @PathVariable String email,
            @RequestParam(required = false) String exclude) {

        Optional<Employee> emp = employeeService.findByEmpEmail(email);

        if (emp.isPresent()) {
            // skip own record
            if (exclude != null && emp.get().getEmpCode().equals(exclude)) {
                return ResponseEntity.ok(false);
            }
            return ResponseEntity.ok(true); // duplicate
        }
        return ResponseEntity.ok(false); // not duplicate
    }

    //check duplicate email
    @GetMapping("/checkEmpPhoneno/{phone}")
    public ResponseEntity<Boolean> checkEmpPhone(
            @PathVariable String phone,
            @RequestParam(required = false) String exclude) {

        Optional<Employee> emp = employeeService.findByEmpPhone(phone);

        if (emp.isPresent()) {
            if (exclude != null && emp.get().getEmpCode().equals(exclude)) {
                return ResponseEntity.ok(false);
            }
            return ResponseEntity.ok(true);
        }
        return ResponseEntity.ok(false);
    }


}
