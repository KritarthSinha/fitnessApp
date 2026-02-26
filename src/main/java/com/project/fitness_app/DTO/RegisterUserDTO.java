package com.project.fitness_app.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class RegisterUserDTO {
    @NotBlank(message = "Email should not be blank")
    @Email(message = "Invalid email")
    private String email;
    @NotBlank(message = "password cant be empty")
    private String password;
    private String firstName;
    private String lastName;
    private int age;
    @NotBlank(message = "gender cant be empty")
    private String gender;
}
