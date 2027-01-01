package com.fmi.agile.planner.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fmi.agile.planner.dto.PaginatedResponse;
import com.fmi.agile.planner.dto.project.ProjectRequest;
import com.fmi.agile.planner.dto.project.ProjectResponse;
import com.fmi.agile.planner.dto.sprint.SprintResponse;
import com.fmi.agile.planner.dto.sprint.summary.SprintSummaryResponse;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.service.ProjectService;
import com.fmi.agile.planner.util.PaginationUtil;
import com.fmi.agile.planner.vo.ProjectStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/projects")
@RequiredArgsConstructor
public class ProjectController {

  private final ProjectService service;

  private final PaginationUtil paginationUtil;

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<PaginatedResponse<ProjectResponse>> getProjects(@PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
    return ResponseEntity.ok(paginationUtil.buildPaginatedResponse(service.getProjects(pageable)));
  }

  @GetMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<ProjectResponse> getProject(@PathVariable Long id) {
    return ResponseEntity.ok(service.getProject(id));
  }

  @GetMapping("/{id}/backlog")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<PaginatedResponse<TaskResponse>> getProjectBacklog(@PathVariable Long id, @PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
    return ResponseEntity.ok(paginationUtil.buildPaginatedResponse(service.getTasksByProjectId(id, pageable)));
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody ProjectRequest projectRequest) {
    ProjectResponse projectResponse = service.createProject(projectRequest);
    return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentRequest().pathSegment("{id}").buildAndExpand(projectResponse.id()).toUri()).body(projectResponse);
  }

  @PutMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<ProjectResponse> updateProject(@PathVariable Long id, @Valid @RequestBody ProjectRequest projectRequest) {
    return ResponseEntity.ok(service.updateProject(id, projectRequest));
  }

  @PutMapping("/{id}/status")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<ProjectResponse> updateProjectStatus(@PathVariable Long id, @RequestParam ProjectStatus projectStatus) {
    return ResponseEntity.ok(service.updateProjectStatus(id, projectStatus));
  }

  @GetMapping("/{id}/sprints/active")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<PaginatedResponse<SprintResponse>> getActiveSprints(@PathVariable Long id, @PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
    return ResponseEntity.ok(paginationUtil.buildPaginatedResponse(service.getActiveSprints(id, pageable)));
  }

  @GetMapping("/{id}/sprints/summary")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<PaginatedResponse<SprintSummaryResponse>> getSprintsSummary(@PathVariable Long id, @PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
    return ResponseEntity.ok(paginationUtil.buildPaginatedResponse(service.getSprintsSummary(id, pageable)));
  }
}
