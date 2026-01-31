package com.example.employee.logo.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeDTO {
    private Long id;

    @NotBlank(message = "Employee name is required")
    @Size(max = 50, message = "Name cannot exceed 50 characters")
    private String empName;

    @Pattern(regexp = "^[A-Za-z][A-Za-z0-9]*$",
            message = "Code must start with a letter and contain only letters & numbers")


    private String empCode;


    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    private String empPhoneno;


    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String empEmailId;

    @Size(min = 8, message = "Password must be at least 8 characters")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[^A-Za-z\\d]).*$",
            message = "Password must contain uppercase, lowercase, number, and special character"
    )
    private String empPassword;

}
