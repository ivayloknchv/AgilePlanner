package com.fmi.agile.planner.dto.project;

import java.time.LocalDateTime;
import java.util.List;

import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.dto.user.UserData;
import com.fmi.agile.planner.vo.ProjectStatus;

public record ProjectResponse(
    Long id,
    String name,
    String description,
    ProjectStatus status,
    UserData lead,
    List<UserData> members,
    List<TaskResponse> backlog,
    LocalDateTime createdAt,
    LocalDateTime modifiedAt) {
}
