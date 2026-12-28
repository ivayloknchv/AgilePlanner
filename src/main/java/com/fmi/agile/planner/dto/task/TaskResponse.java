package com.fmi.agile.planner.dto.task;

import java.time.LocalDateTime;
import java.util.List;

import com.fmi.agile.planner.dto.comment.CommentResponse;
import com.fmi.agile.planner.dto.project.ProjectInfo;
import com.fmi.agile.planner.dto.user.UserData;
import com.fmi.agile.planner.vo.TaskPriority;
import com.fmi.agile.planner.vo.TaskStatus;
import com.fmi.agile.planner.vo.TaskType;

public record TaskResponse(
    Long id,
    String title,
    TaskType type,
    TaskPriority priority,
    String description,
    ProjectInfo project,
    List<String> sprints,
    UserData reporter,
    UserData assignee,
    int estimatedEffort,
    TaskStatus status,
    List<CommentResponse> comments,
    LocalDateTime created,
    LocalDateTime modified) {
}
