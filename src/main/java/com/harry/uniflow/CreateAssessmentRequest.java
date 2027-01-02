package com.harry.uniflow;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateAssessmentRequest(
        @NotBlank(message = "Title is required") String title,

        @NotNull(message = "Weight is required")
        @Min(value = 0, message = "Weight must be 0-100")
        @Max(value = 100, message = "Weight must be 0-100") Double weightPercent,

        @Min(value = 0, message = "Mark must be 0-100")
        @Max(value = 100, message = "Mark must be 0-100") Double mark,

        LocalDate dueDate,

        @Min(value = 0, message = "Hurdle must be 0-100")
        @Max(value = 100, message = "Hurdle must be 0-100") Double hurdle) {
}