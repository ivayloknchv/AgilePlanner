package com.fmi.agile.planner.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.fmi.agile.planner.dto.project.ProjectRequest;
import com.fmi.agile.planner.dto.project.ProjectResponse;
import com.fmi.agile.planner.dto.sprint.SprintResponse;
import com.fmi.agile.planner.dto.sprint.summary.SprintSummaryResponse;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.vo.ProjectStatus;

public interface ProjectService {
  Page<ProjectResponse> getProjects(Pageable pageable);

  ProjectResponse getProject(Long id);

  Page<TaskResponse> getTasksByProjectId(Long id, Pageable pageable);

  ProjectResponse createProject(ProjectRequest projectRequest);

  ProjectResponse updateProject(Long id, ProjectRequest projectRequest);

  ProjectResponse updateProjectStatus(Long id, ProjectStatus projectStatus);

  Page<SprintResponse> getActiveSprints(Long id, Pageable pageable);

  Page<SprintSummaryResponse> getSprintsSummary(Long id, Pageable pageable);
}
