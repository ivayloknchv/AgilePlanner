package com.fmi.agile.planner.controller;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fmi.agile.planner.dto.PaginatedResponse;
import com.fmi.agile.planner.dto.comment.CommentRequest;
import com.fmi.agile.planner.dto.comment.CommentResponse;
import com.fmi.agile.planner.dto.task.TaskRequest;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.service.TaskService;
import com.fmi.agile.planner.util.PaginationUtil;
import com.fmi.agile.planner.vo.TaskStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
public class TaskController {

  private final TaskService service;

  private final PaginationUtil paginationUtil;

  @GetMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<TaskResponse> getTask(@PathVariable Long id) {
    return ResponseEntity.ok(service.getTask(id));
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest taskRequest) {
    TaskResponse taskResponse = service.createTask(taskRequest);
    return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentRequest().pathSegment("{id}").buildAndExpand(taskResponse.id()).toUri()).body(taskResponse);
  }

  @PutMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @Valid @RequestBody TaskRequest taskRequest) {
    return ResponseEntity.ok(service.updateTask(id, taskRequest));
  }

  @PutMapping("/{id}/status")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<TaskResponse> updateTaskStatus(@PathVariable Long id, @RequestParam TaskStatus taskStatus) {
    return ResponseEntity.ok(service.updateTaskStatus(id, taskStatus));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
    service.deleteTask(id);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/{id}/comments")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<PaginatedResponse<CommentResponse>> getTaskComments(@PathVariable Long id, @PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
    return ResponseEntity.ok(paginationUtil.buildPaginatedResponse(service.getTaskComments(id, pageable)));
  }

  @PostMapping("/{id}/comments")
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<CommentResponse> addCommentToTask(@PathVariable Long id, @Valid @RequestBody CommentRequest commentRequest) {
    CommentResponse commentResponse = service.addCommentToTask(id, commentRequest);
    return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentRequest().build().toUri()).body(commentResponse);
  }
}
