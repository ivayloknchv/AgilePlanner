package com.fmi.agile.planner.service;

import java.util.List;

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

  List<CommentResponse> getTaskComments(Long id);

  CommentResponse addCommentToTask(Long id, CommentRequest commentRequest);
}
