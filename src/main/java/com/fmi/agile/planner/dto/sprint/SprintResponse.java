package com.fmi.agile.planner.dto.sprint;

import java.time.LocalDateTime;
import java.util.List;

import com.fmi.agile.planner.dto.project.ProjectInfo;
import com.fmi.agile.planner.dto.sprint.summary.SprintSummaryResponse;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.dto.user.UserData;
import com.fmi.agile.planner.vo.SprintStatus;

public record SprintResponse(
    Long id,
    String name,
    SprintStatus status,
    LocalDateTime startDate,
    LocalDateTime endDate,
    ProjectInfo project,
    UserData creator,
    List<TaskResponse> sprintTasks,
    LocalDateTime createdAt,
    LocalDateTime modifiedAt,
    SprintSummaryResponse sprintSummary) {
}
