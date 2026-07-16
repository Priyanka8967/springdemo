package com.priyanka.springbootwebproject.dto;

import com.priyanka.springbootwebproject.annotation.EmployeeRoleValidation;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EmployeeDto {
    private Integer id;
    @NotEmpty(message = "Required field in employee: name")
    private String name;
    @Email(message = "Email should be valid")
    private String email;
    @Max(value = 80,message = "Age should not be greater than 80")
    @Min(value=18, message = "Age should not be less than 18")
    private Integer age;
    @PastOrPresent(message = "Date should be Past or Today only")
    private LocalDate dateOfJoining;
    @AssertTrue(message = "Employee should be active")
    private Boolean isActive;
    @EmployeeRoleValidation
    private String role;
}
