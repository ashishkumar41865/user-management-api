package com.example.userapi.dto;

import jakarta.validation.constraints.*;

public record UserRequest(
        @NotBlank(message = "name is required")
        @Size(min = 2, max = 100, message = "name must be 2 to 100 characters")
        String name,

        @NotBlank(message = "email is required")
        @Email(message = "email must be a valid address")
        String email,

        @Min(value = 0, message = "age cannot be negative")
        @Max(value = 120, message = "age must be 120 or less")
        Integer age
) {}
