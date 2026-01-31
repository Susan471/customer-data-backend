package com.example.employee.logo.controller;

import com.example.employee.logo.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/employees")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PreValidation {
    private final EmployeeRepository employeeRepository;

    // get empcode to check exist or notg
    @GetMapping("/checkEmpCode/{empCode}")
    public ResponseEntity<Boolean>checkEmployeeCode(@PathVariable String empCode){
        boolean exists =employeeRepository.existsByEmpCode(empCode);
        return ResponseEntity.ok(exists);
    }

    //get empphoneno to check exist or not
    @GetMapping("/checkEmpPhoneno/{empPhoneno}")
    public ResponseEntity<Boolean>checkEmployeePhoneno(@PathVariable String empPhoneno){
        boolean exists =employeeRepository.existsByEmpPhoneno(empPhoneno);
        return ResponseEntity.ok(exists);
    }

    //get empemail to check exist or not
    @GetMapping("/checkEmpEmail/{empEmail}")
    public ResponseEntity<Boolean>checkEmployeeEmail(@PathVariable String empEmail){
        boolean exists= employeeRepository.existsByEmpEmailId(empEmail);
        return ResponseEntity.ok(exists);
    }

    //

}
