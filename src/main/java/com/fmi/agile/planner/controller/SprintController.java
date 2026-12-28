package com.fmi.agile.planner.controller;

import java.util.List;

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

import com.fmi.agile.planner.dto.sprint.SprintRequest;
import com.fmi.agile.planner.dto.sprint.SprintResponse;
import com.fmi.agile.planner.dto.sprint.StartSprintRequest;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.service.SprintService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/sprints")
@RequiredArgsConstructor
public class SprintController {

  private final SprintService service;

  @GetMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<SprintResponse> getSprint(@PathVariable Long id) {
    return ResponseEntity.ok(service.getSprint(id));
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<SprintResponse> createSprint(@Valid @NotNull @RequestBody SprintRequest sprintRequest) {
    return ResponseEntity.status(HttpStatus.CREATED).body(service.createSprint(sprintRequest));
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
  public ResponseEntity<List<TaskResponse>> getTasksBySprint(@PathVariable Long id) {
    return ResponseEntity.ok(service.getTasksBySprint(id));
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
