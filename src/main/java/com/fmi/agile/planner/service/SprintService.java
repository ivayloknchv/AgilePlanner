package com.fmi.agile.planner.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.fmi.agile.planner.dto.sprint.SprintRequest;
import com.fmi.agile.planner.dto.sprint.SprintResponse;
import com.fmi.agile.planner.dto.sprint.StartSprintRequest;
import com.fmi.agile.planner.dto.task.TaskResponse;
import jakarta.transaction.Transactional;

public interface SprintService {
  SprintResponse getSprint(Long id);

  SprintResponse createSprint(SprintRequest sprintRequest);

  SprintResponse updateSprint(Long id, SprintRequest sprintRequest);

  Page<TaskResponse> getTasksBySprint(Long sprintId, Pageable pageable);

  SprintResponse startSprint(Long id, StartSprintRequest startSprintRequest);

  SprintResponse completeSprint(Long id);

  @Transactional
  SprintResponse addTasksToSprint(Long id, List<Long> sprintTaskIds);

  @Transactional
  SprintResponse removeTasksFromSprint(Long id, List<Long> sprintTaskIds);
}
