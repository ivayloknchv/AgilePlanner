package com.fmi.agile.planner.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.Project;
import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.dto.project.ProjectInfo;
import com.fmi.agile.planner.dto.project.ProjectRequest;
import com.fmi.agile.planner.dto.project.ProjectResponse;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.repository.TaskRepository;
import com.fmi.agile.planner.util.IDResolver;
import com.fmi.agile.planner.vo.ProjectStatus;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProjectMapper {
  private final IDResolver idResolver;
  private final TaskRepository taskRepository;
  private final UserMapper userMapper;
  private final TaskMapper taskMapper;

  public ProjectInfo toProjectInfo(Project project) {
    return project != null ? new ProjectInfo(project.getId(), project.getName()) : null;
  }

  public Project toEntity(ProjectRequest projectRequest) {
    return Project.builder()
        .name(projectRequest.name())
        .description(projectRequest.description())
        .status(ProjectStatus.TO_DO)
        .lead(idResolver.resolveUser(projectRequest.leadId()))
        .members(toProjectParticipants(projectRequest.membersIds()))
        .build();
  }

  public Project updateProjectEntity(Project project, ProjectRequest projectRequest) {
    project.setName(projectRequest.name());
    project.setDescription(projectRequest.description());
    project.setLead(idResolver.resolveUser(projectRequest.leadId()));
    project.setMembers(toProjectParticipants(projectRequest.membersIds()));

    return project;
  }

  private List<User> toProjectParticipants(List<Long> membersIds) {
    return membersIds != null ? membersIds.stream().map(idResolver::resolveUser).toList() : null;
  }

  public ProjectResponse toDTO(Project project) {
    return new ProjectResponse(project.getId(), project.getName(), project.getDescription(), project.getStatus(), userMapper.toUserData(project.getLead()), project.getMembers().stream().map(userMapper::toUserData).toList(), getProjectBacklog(project), project.getCreatedAt(), project.getModifiedAt());
  }

  private List<TaskResponse> getProjectBacklog(Project project) {
    return taskRepository.findTasksByProject(project).stream().map(taskMapper::toDTO).toList();
  }
}
