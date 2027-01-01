package com.fmi.agile.planner.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.fmi.agile.planner.dto.comment.CommentRequest;
import com.fmi.agile.planner.dto.comment.CommentResponse;
import com.fmi.agile.planner.dto.task.TaskRequest;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.vo.TaskStatus;

public interface TaskService {
  TaskResponse getTask(Long id);

  TaskResponse createTask(TaskRequest taskRequest);

  TaskResponse updateTask(Long id, TaskRequest taskRequest);

  TaskResponse updateTaskStatus(Long id, TaskStatus taskStatus);

  void deleteTask(Long id);

  Page<CommentResponse> getTaskComments(Long id, Pageable pageable);

  CommentResponse addCommentToTask(Long id, CommentRequest commentRequest);
}
