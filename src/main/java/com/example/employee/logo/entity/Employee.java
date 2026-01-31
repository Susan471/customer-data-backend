package com.example.employee.logo.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "employeedata")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false, length = 50)
    private String empName;

    @Column(name = "code", nullable = false, unique = true, length = 30)
    private String empCode;

    @Column(name = "phoneno", nullable = false, unique = true, length = 15)
    private String empPhoneno;

    @Column(name = "emailid", nullable = false, unique = true, length = 100)
    private String empEmailId;

    @Column(name="password", nullable = false,length=20)
    private  String empPassword;

    // Prevent JSON from including this field — fixes bytea/bigint error

    @JsonIgnore
    @Column(name = "logo", columnDefinition = "BYTEA")
    private byte[] empLogo;


}
