package com.fmi.agile.planner.dto.project;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProjectRequest(
    @NotBlank(message = "Project name cannot be null or blank.") @Size(max = 128, message = "Project name must be maximum 128 characters long.") String name,
    @NotBlank(message = "Project description cannot be null or blank.") @Size(min = 2500, message = "Project description must be maximum 2500 characters long.") String description,
    @NotNull(message = "Project lead Id cannot be null") Long leadId,
    List<Long> membersIds
) {
}
