package com.harry.uniflow;

import jakarta.validation.constraints.NotBlank;

public record CreateSubjectRequest(@NotBlank(message = "Code is required") String code,
        @NotBlank(message = "Name is required") String name) {
}
