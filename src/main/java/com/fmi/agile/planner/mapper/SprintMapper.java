package com.fmi.agile.planner.mapper;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.Sprint;
import com.fmi.agile.planner.dto.project.ProjectInfo;
import com.fmi.agile.planner.dto.sprint.SprintRequest;
import com.fmi.agile.planner.dto.sprint.SprintResponse;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.dto.user.UserData;
import com.fmi.agile.planner.repository.SprintSummaryRepository;
import com.fmi.agile.planner.repository.TaskRepository;
import com.fmi.agile.planner.util.AuthUtil;
import com.fmi.agile.planner.util.IDResolver;
import com.fmi.agile.planner.vo.SprintStatus;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SprintMapper {
  private final AuthUtil authUtil;
  private final IDResolver idResolver;
  private final TaskRepository taskRepository;
  private final TaskMapper taskMapper;
  private final SprintSummaryMapper sprintSummaryMapper;
  private final SprintSummaryRepository sprintSummaryRepository;

  public Sprint toEntity(SprintRequest sprintRequest) {
    return Sprint.builder()
        .name(sprintRequest.name())
        .status(SprintStatus.FUTURE)
        .project(idResolver.resolveProject(sprintRequest.projectId()))
        .owner(authUtil.getLoggedUser())
        .build();
  }

  public Sprint updateSprintEntity(Sprint sprint, SprintRequest sprintRequest) {
    sprint.setName(sprintRequest.name());
    sprint.setProject(idResolver.resolveProject(sprintRequest.projectId()));

    return sprint;
  }

  public SprintResponse toDTO(Sprint sprint) {
    return new SprintResponse(
        sprint.getId(),
        sprint.getName(),
        sprint.getStatus(),
        sprint.getStart(),
        sprint.getEnd(),
        new ProjectInfo(sprint.getProject().getId(), sprint.getProject().getName()),
        new UserData(sprint.getOwner().getId(), sprint.getOwner().getUsername()),
        getSprintTasks(sprint),
        sprint.getCreatedAt(),
        sprint.getModifiedAt(),
        sprintSummaryRepository.findBySprint(sprint).map(sprintSummaryMapper::toDTO).orElse(null));
  }

  private List<TaskResponse> getSprintTasks(Sprint sprint) {
    return sprint != null ?
        taskRepository.findTasksBySprint(sprint).stream().map(taskMapper::toDTO).toList()
        : Collections.emptyList();
  }
}
