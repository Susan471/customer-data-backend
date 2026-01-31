package com.example.employee.logo.repository;

import com.example.employee.logo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;


@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    boolean existsByEmpCode(String empCode);
    boolean existsByEmpEmailId(String empEmailId);
    boolean existsByEmpPhoneno(String empPhoneno);
    Employee findByEmpCode(String empCode);
    Employee findByEmpCodeAndEmpPassword(String empCode,String empPassword);
    Optional<Employee> findByEmpPhoneno(String empPhoneno);
    Optional<Employee> findByEmpEmailId(String empEmailId);

}
