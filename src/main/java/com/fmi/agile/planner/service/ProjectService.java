package com.fmi.agile.planner.service;

import java.util.List;

import com.fmi.agile.planner.dto.project.ProjectRequest;
import com.fmi.agile.planner.dto.project.ProjectResponse;
import com.fmi.agile.planner.dto.sprint.SprintResponse;
import com.fmi.agile.planner.dto.sprint.summary.SprintSummaryResponse;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.vo.ProjectStatus;

public interface ProjectService {
  List<ProjectResponse> getProjects();

  ProjectResponse getProject(Long id);

  List<TaskResponse> getTasksByProjectId(Long id);

  ProjectResponse createProject(ProjectRequest projectRequest);

  ProjectResponse updateProject(Long id, ProjectRequest projectRequest);

  ProjectResponse updateProjectStatus(Long id, ProjectStatus projectStatus);

  List<SprintResponse> getActiveSprints(Long id);

  List<SprintSummaryResponse> getSprintsSummary(Long id);
}
