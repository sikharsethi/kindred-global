package com.kindred_backend.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

public record CreateUserRequest(
        @NotBlank @Size(max = 80) String name,
        @NotBlank @Email @Size(max = 120) String email,
        @NotNull @Min(18) @Max(120) Integer age,
        @NotBlank String city,
        @NotBlank String country,
        @NotBlank String region,
        @NotBlank String timezone,
        @NotBlank String connectionGoal,
        @Size(max = 500) String bio,
        Set<String> interests,
        String nativeLanguage,
        String learningLanguage
) {}