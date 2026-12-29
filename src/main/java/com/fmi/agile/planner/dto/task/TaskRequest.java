package com.fmi.agile.planner.dto.task;

import com.fmi.agile.planner.vo.TaskPriority;
import com.fmi.agile.planner.vo.TaskType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TaskRequest(
    @NotBlank(message = "Title cannot be null or blank.") @Size(max = 256, message = "Task title must be maximum 256 characters long.") String title,
    @NotNull(message = "Task type cannot be null.") TaskType type,
    @NotNull(message = "Task priority cannot be null.") TaskPriority priority,
    @NotBlank(message = "Title description cannot be null or blank.") @Size(max = 2500, message = "Task description must be maximum 2500 characters long.") String description,
    @NotNull(message = "Project Id cannot be null.") Long projectId,
    @NotNull(message = "Reporter Id cannot be null.") Long reporterId,
    Long assigneeId) {
}
