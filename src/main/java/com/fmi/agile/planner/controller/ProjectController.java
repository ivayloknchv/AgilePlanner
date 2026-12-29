package com.fmi.agile.planner.controller;

import java.util.List;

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

import com.fmi.agile.planner.dto.project.ProjectRequest;
import com.fmi.agile.planner.dto.project.ProjectResponse;
import com.fmi.agile.planner.dto.sprint.SprintResponse;
import com.fmi.agile.planner.dto.sprint.summary.SprintSummaryResponse;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.service.ProjectService;
import com.fmi.agile.planner.vo.ProjectStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/projects")
@RequiredArgsConstructor
public class ProjectController {

  private final ProjectService service;

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<List<ProjectResponse>> getProjects() {
    return ResponseEntity.ok(service.getProjects());
  }

  @GetMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<ProjectResponse> getProject(@PathVariable Long id) {
    return ResponseEntity.ok(service.getProject(id));
  }

  @GetMapping("/{id}/backlog")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<List<TaskResponse>> getProjectBacklog(@PathVariable Long id) {
    return ResponseEntity.ok(service.getTasksByProjectId(id));
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody ProjectRequest projectRequest) {
    return ResponseEntity.status(HttpStatus.CREATED).body(service.createProject(projectRequest));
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
  public ResponseEntity<List<SprintResponse>> getActiveSprints(@PathVariable Long id) {
    return ResponseEntity.ok(service.getActiveSprints(id));
  }

  @GetMapping("/{id}/sprints/summary")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<List<SprintSummaryResponse>> getSprintsSummary(@PathVariable Long id) {
    return ResponseEntity.ok(service.getSprintsSummary(id));
  }
}
