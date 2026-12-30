package com.fmi.agile.planner.mapper;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.Project;
import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.dto.project.ProjectRequest;
import com.fmi.agile.planner.dto.project.ProjectResponse;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.dto.user.UserData;
import com.fmi.agile.planner.repository.TaskRepository;
import com.fmi.agile.planner.util.IDResolver;
import com.fmi.agile.planner.vo.ProjectStatus;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProjectMapper {
  private final IDResolver idResolver;
  private final TaskRepository taskRepository;
  private final TaskMapper taskMapper;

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

  private Set<User> toProjectParticipants(List<Long> membersIds) {
    return Optional.ofNullable(membersIds)
        .map(ids -> ids
            .stream()
            .map(idResolver::resolveUser)
            .collect(Collectors.toSet()))
        .orElse(new HashSet<>());
  }

  public ProjectResponse toDTO(Project project) {
    return new ProjectResponse(
        project.getId(),
        project.getName(),
        project.getDescription(),
        project.getStatus(),
        new UserData(project.getLead().getId(), project.getLead().getUsername()),
        toMembersUserData(project.getMembers()),
        getProjectBacklog(project), project.getCreatedAt(),
        project.getModifiedAt());
  }

  private Set<UserData> toMembersUserData(Set<User> members) {
    return Optional.ofNullable(members)
        .map(membersSet ->
            membersSet
                .stream()
                .map(member ->
                    new UserData(member.getId(), member.getUsername()))
                .collect(Collectors.toSet()))
        .orElse(new HashSet<>());
  }

  private List<TaskResponse> getProjectBacklog(Project project) {
    return taskRepository.findTasksByProject(project).stream().map(taskMapper::toDTO).toList();
  }
}
