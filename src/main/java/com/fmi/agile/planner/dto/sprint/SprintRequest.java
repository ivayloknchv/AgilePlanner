package com.fmi.agile.planner.dto.sprint;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SprintRequest(
    @NotNull(message = "Sprint name cannot be null or blank.") @Size(min = 2, max = 64, message = "Sprint name must be between 2 and 64 characters long.") String name,
    @NotNull(message = "Project Id cannot be null.") Long projectId,
    @NotNull(message = "Owner Id cannot be null.") Long ownerId) {
}
