package com.fmi.agile.planner.dto.sprint;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public record StartSprintRequest(@NotNull(message = "Start cannot be null.") LocalDateTime start, @NotNull(message = "End cannot be null.") LocalDateTime end) {
}
