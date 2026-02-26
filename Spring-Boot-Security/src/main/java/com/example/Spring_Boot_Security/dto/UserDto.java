package com.example.Spring_Boot_Security.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Клас DTO (Data Transfer Object)
// для передачі даних між клієнтом і сервером.
// Клас UserDto для передачі даних між
// рівнем контролера та рівнем презентації.
// Клас використовується для зв'язування даних
// з формою у презентації.
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private Long id;

    @NotEmpty(message = "Name should not be empty")
    private String name;

    @NotEmpty(message = "Phone should not be empty")
    private String phone;

    @NotEmpty(message = "Email should not be empty")
    @Email
    private String email;

    @NotEmpty(message = "Password should not be empty")
    private String password;
}
