package com.example.twitter.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequestDto(
        @NotNull
        @NotBlank
        @NotEmpty
        @Size(max = 30)
        String username,

        @NotNull
        @NotBlank
        @NotEmpty
        @Size(max = 100)
        String password,

        @NotNull
        @NotBlank
        @NotEmpty
        @Size(max = 100)
        String email
) {
}
