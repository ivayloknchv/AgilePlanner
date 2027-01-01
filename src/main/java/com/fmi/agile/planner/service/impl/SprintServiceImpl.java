package com.fmi.agile.planner.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fmi.agile.planner.domain.Project;
import com.fmi.agile.planner.domain.Sprint;
import com.fmi.agile.planner.domain.SprintSummary;
import com.fmi.agile.planner.domain.Task;
import com.fmi.agile.planner.dto.sprint.SprintRequest;
import com.fmi.agile.planner.dto.sprint.SprintResponse;
import com.fmi.agile.planner.dto.sprint.StartSprintRequest;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.exception.AccessDeniedException;
import com.fmi.agile.planner.exception.EntityNotFoundException;
import com.fmi.agile.planner.exception.InvalidArgumentException;
import com.fmi.agile.planner.mapper.SprintMapper;
import com.fmi.agile.planner.mapper.TaskMapper;
import com.fmi.agile.planner.repository.SprintRepository;
import com.fmi.agile.planner.repository.SprintSummaryRepository;
import com.fmi.agile.planner.repository.TaskRepository;
import com.fmi.agile.planner.service.SprintService;
import com.fmi.agile.planner.util.AuthUtil;
import com.fmi.agile.planner.util.Constants;
import com.fmi.agile.planner.util.SprintSummaryCalculator;
import com.fmi.agile.planner.vo.SprintStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SprintServiceImpl implements SprintService {
  private final AuthUtil authUtil;
  private final SprintMapper sprintMapper;
  private final SprintSummaryCalculator sprintSummaryCalculator;
  private final SprintSummaryRepository sprintSummaryRepository;
  private final SprintRepository sprintRepository;
  private final TaskMapper taskMapper;
  private final TaskRepository taskRepository;

  @Override
  public SprintResponse getSprint(Long id) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.SPRINT_ID_NULL);
    }

    Sprint sprint = sprintRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.SPRINT_NOT_FOUND, id)));
    return sprintMapper.toDTO(sprint);
  }

  @Override
  public SprintResponse createSprint(SprintRequest sprintRequest) {
    if (sprintRequest == null) {
      throw new InvalidArgumentException(Constants.SPRINT_REQUEST_NULL);
    }

    Sprint sprint = sprintMapper.toEntity(sprintRequest);
    if (!authUtil.canModifySprint(sprint)) {
      throw new AccessDeniedException(Constants.CANNOT_CREATE_SPRINT);
    }

    sprintRepository.save(sprint);
    return sprintMapper.toDTO(sprint);
  }

  @Override
  public SprintResponse updateSprint(Long id, SprintRequest sprintRequest) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.SPRINT_ID_NULL);
    } else if (sprintRequest == null) {
      throw new InvalidArgumentException(Constants.SPRINT_REQUEST_NULL);
    }

    Sprint sprint = sprintRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.SPRINT_NOT_FOUND, id)));
    if (!authUtil.canModifySprint(sprint)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_SPRINT);
    }

    sprint = sprintMapper.updateSprintEntity(sprint, sprintRequest);
    sprintRepository.save(sprint);
    return sprintMapper.toDTO(sprint);
  }

  @Override
  public Page<TaskResponse> getTasksBySprint(Long sprintId, Pageable pageable) {
    if (sprintId == null) {
      throw new InvalidArgumentException(Constants.SPRINT_ID_NULL);
    }

    Sprint sprint = sprintRepository.findById(sprintId).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.SPRINT_NOT_FOUND, sprintId)));
    return taskRepository.findTasksBySprint(sprint, pageable).map(taskMapper::toDTO);
  }

  @Override
  public SprintResponse startSprint(Long id, StartSprintRequest startSprintRequest) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.SPRINT_ID_NULL);
    } else if (startSprintRequest == null) {
      throw new InvalidArgumentException(Constants.START_SPRINT_REQUEST_NULL);
    }

    Sprint sprint = sprintRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.SPRINT_NOT_FOUND, id)));
    if (!authUtil.canModifySprint(sprint)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_SPRINT);
    }

    sprint.setStart(startSprintRequest.start());
    sprint.setEnd(startSprintRequest.end());
    sprint.setStatus(SprintStatus.ACTIVE);
    sprintRepository.save(sprint);

    return sprintMapper.toDTO(sprint);
  }

  @Override
  public SprintResponse completeSprint(Long id) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.SPRINT_ID_NULL);
    }

    Sprint sprint = sprintRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.SPRINT_NOT_FOUND, id)));
    if (!authUtil.canModifySprint(sprint)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_SPRINT);
    }

    sprint.setStatus(SprintStatus.COMPLETED);
    sprintRepository.save(sprint);

    SprintSummary sprintSummary = sprintSummaryCalculator.calculateSummary(sprint);
    sprintSummaryRepository.save(sprintSummary);

    return sprintMapper.toDTO(sprint);
  }

  @Transactional
  @Override
  public SprintResponse addTasksToSprint(Long id, List<Long> sprintTaskIds) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.SPRINT_ID_NULL);
    } else if (sprintTaskIds == null) {
      throw new InvalidArgumentException(Constants.TASK_IDS_NULL);
    }

    Sprint sprint = sprintRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.SPRINT_NOT_FOUND, id)));
    if (!authUtil.canAddAndRemoveTasksFromSprint(sprint)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_SPRINT);
    }

    Project associatedProject = sprint.getProject();
    List<Task> tasks = sprintTaskIds.stream().map(taskId -> taskRepository.findById(taskId).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.TASK_NOT_FOUND, taskId)))).toList();
    for (Task task : tasks) {
      if (!task.getProject().equals(associatedProject)) {
        throw new AccessDeniedException(String.format(Constants.TASK_NOT_PART_OF_PROJECT, task.getTitle(), associatedProject.getName()));
      }
      task.getSprints().add(sprint);
    }

    taskRepository.saveAll(tasks);
    return sprintMapper.toDTO(sprint);
  }

  @Transactional
  @Override
  public SprintResponse removeTasksFromSprint(Long id, List<Long> sprintTaskIds) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.SPRINT_ID_NULL);
    } else if (sprintTaskIds == null) {
      throw new InvalidArgumentException(Constants.TASK_IDS_NULL);
    }

    Sprint sprint = sprintRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.SPRINT_NOT_FOUND, id)));
    if (!authUtil.canAddAndRemoveTasksFromSprint(sprint)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_SPRINT);
    }

    List<Task> tasks = sprintTaskIds.stream().map(taskId -> taskRepository.findById(taskId).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.TASK_NOT_FOUND, taskId)))).toList();
    tasks.forEach(task -> task.getSprints().remove(sprint));
    taskRepository.saveAll(tasks);
    return sprintMapper.toDTO(sprint);
  }
}
