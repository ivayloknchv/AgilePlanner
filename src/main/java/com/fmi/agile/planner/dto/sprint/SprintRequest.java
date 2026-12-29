package com.fmi.agile.planner.dto.sprint;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SprintRequest(
    @NotBlank(message = "Sprint name cannot be null or blank.") @Size(max = 64, message = "Sprint name must be maximum 64 characters long.") String name,
    @NotNull(message = "Project Id cannot be null.") Long projectId) {
}
