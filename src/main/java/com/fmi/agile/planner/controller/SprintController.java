package com.fmi.agile.planner.controller;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fmi.agile.planner.dto.PaginatedResponse;
import com.fmi.agile.planner.dto.sprint.SprintRequest;
import com.fmi.agile.planner.dto.sprint.SprintResponse;
import com.fmi.agile.planner.dto.sprint.StartSprintRequest;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.service.SprintService;
import com.fmi.agile.planner.util.PaginationUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/sprints")
@RequiredArgsConstructor
public class SprintController {

  private final SprintService service;

  private final PaginationUtil paginationUtil;

  @GetMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<SprintResponse> getSprint(@PathVariable Long id) {
    return ResponseEntity.ok(service.getSprint(id));
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<SprintResponse> createSprint(@Valid @RequestBody SprintRequest sprintRequest) {
    SprintResponse sprintResponse = service.createSprint(sprintRequest);
    return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentRequest().pathSegment("{id}").buildAndExpand(sprintResponse.id()).toUri()).body(sprintResponse);
  }

  @PutMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<SprintResponse> updateSprint(@PathVariable Long id, @Valid @RequestBody SprintRequest sprintRequest) {
    return ResponseEntity.ok(service.updateSprint(id, sprintRequest));
  }

  @PutMapping("/{id}/start")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<SprintResponse> startSprint(@PathVariable Long id, @Valid @RequestBody StartSprintRequest startSprintRequest) {
    return ResponseEntity.ok(service.startSprint(id, startSprintRequest));
  }

  @PutMapping("/{id}/end")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<SprintResponse> endSprint(@PathVariable Long id) {
    return ResponseEntity.ok(service.completeSprint(id));
  }

  @GetMapping("/{id}/tasks")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<PaginatedResponse<TaskResponse>> getTasksBySprint(@PathVariable Long id, @PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
    return ResponseEntity.ok(paginationUtil.buildPaginatedResponse(service.getTasksBySprint(id, pageable)));
  }

  @PutMapping("/{id}/tasks")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<SprintResponse> addTasksToSprint(@PathVariable Long id, @Valid @RequestBody List<Long> sprintTaskIds) {
    return ResponseEntity.ok(service.addTasksToSprint(id, sprintTaskIds));
  }

  @DeleteMapping("/{id}/tasks")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<SprintResponse> removeTasksFromSprint(@PathVariable Long id, @Valid @RequestBody List<Long> sprintTaskIds) {
    return ResponseEntity.ok(service.removeTasksFromSprint(id, sprintTaskIds));
  }
}
