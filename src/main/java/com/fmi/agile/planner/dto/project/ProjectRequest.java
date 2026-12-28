package com.fmi.agile.planner.dto.project;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProjectRequest(
    @NotNull(message = "Project name cannot be null or blank.") @Size(min = 2, max = 128) String name,
    @Size(min = 2500, message = "Project description must be maximum 2500 symbols long.") String description,
    @NotNull(message = "Project lead Id cannot be null") Long leadId,
    List<Long> membersIds
) {
}
