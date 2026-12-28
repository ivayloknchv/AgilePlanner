package com.fmi.agile.planner.dto.user;

import java.time.LocalDateTime;
import java.util.List;

import com.fmi.agile.planner.dto.project.ProjectInfo;
import com.fmi.agile.planner.vo.UserRole;

public record UserResponse(
    Long id,
    String firstName,
    String lastName,
    String username,
    UserRole role,
    List<ProjectInfo> ledProjects,
    List<ProjectInfo> projects,
    String email,
    LocalDateTime createdAt,
    LocalDateTime modifiedAt) {
}
