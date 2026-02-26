package com.project.fitness_app.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
public class UserDTO {
    private String id;
    private String email;
 //   private String password;
    private String firstName;
    private String lastName;
    private String gender;
    private int age;
    private LocalDateTime createdAt;
    private LocalDateTime updateAt;
}
