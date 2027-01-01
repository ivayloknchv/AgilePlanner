package com.fmi.agile.planner.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fmi.agile.planner.domain.Comment;
import com.fmi.agile.planner.domain.Task;
import com.fmi.agile.planner.dto.comment.CommentRequest;
import com.fmi.agile.planner.dto.comment.CommentResponse;
import com.fmi.agile.planner.dto.task.TaskRequest;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.exception.AccessDeniedException;
import com.fmi.agile.planner.exception.EntityNotFoundException;
import com.fmi.agile.planner.exception.InvalidActionException;
import com.fmi.agile.planner.exception.InvalidArgumentException;
import com.fmi.agile.planner.mapper.CommentMapper;
import com.fmi.agile.planner.mapper.TaskMapper;
import com.fmi.agile.planner.repository.CommentRepository;
import com.fmi.agile.planner.repository.TaskRepository;
import com.fmi.agile.planner.service.TaskService;
import com.fmi.agile.planner.util.AuthUtil;
import com.fmi.agile.planner.util.Constants;
import com.fmi.agile.planner.vo.TaskStatus;
import com.fmi.agile.planner.vo.UserStatus;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
  private final AuthUtil authUtil;
  private final TaskMapper taskMapper;
  private final TaskRepository taskRepository;
  private final CommentMapper commentMapper;
  private final CommentRepository commentRepository;

  @Override
  public TaskResponse getTask(Long id) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.TASK_ID_NULL);
    }

    Task task = taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.TASK_NOT_FOUND, id)));
    return taskMapper.toDTO(task);
  }

  @Override
  public TaskResponse createTask(TaskRequest taskRequest) {
    if (taskRequest == null) {
      throw new InvalidArgumentException(Constants.TASK_REQUEST_NULL);
    }

    Task task = taskMapper.toEntity(taskRequest);
    if (!authUtil.canUpdateTask(task)) {
      throw new AccessDeniedException(Constants.CANNOT_CREATE_TASK);
    } else if (task.getAssignee() != null && task.getAssignee().getStatus() != UserStatus.ACTIVE) {
      throw new InvalidActionException(Constants.TASK_ASSIGNEE_INACTIVE);
    } else if (task.getReporter().getStatus() != UserStatus.ACTIVE) {
      throw new InvalidActionException(Constants.TASK_REPOSTER_INACTIVE);
    }

    taskRepository.save(task);
    return taskMapper.toDTO(task);
  }

  @Override
  public TaskResponse updateTask(Long id, TaskRequest taskRequest) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.TASK_ID_NULL);
    } else if (taskRequest == null) {
      throw new InvalidArgumentException(Constants.TASK_REQUEST_NULL);
    }

    Task task = taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.TASK_NOT_FOUND, id)));
    task = taskMapper.updateTaskEntity(task, taskRequest);
    if (!authUtil.canUpdateTask(task)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_TASK);
    }

    taskRepository.save(task);
    return taskMapper.toDTO(task);
  }

  @Override
  public TaskResponse updateTaskStatus(Long id, TaskStatus taskStatus) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.TASK_ID_NULL);
    } else if (taskStatus == null) {
      throw new InvalidArgumentException(Constants.TASK_STATUS_NULL);
    }

    Task task = taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.TASK_NOT_FOUND, id)));
    if (!authUtil.canUpdateTask(task)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_TASK);
    }

    task.setStatus(taskStatus);
    taskRepository.save(task);
    return taskMapper.toDTO(task);
  }

  @Override
  public void deleteTask(Long id) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.TASK_ID_NULL);
    }

    Task task = taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.TASK_NOT_FOUND, id)));
    if (!authUtil.canDeleteTask(task)) {
      throw new AccessDeniedException(Constants.CANNOT_DELETE_TASK);
    }

    taskRepository.deleteById(id);
  }

  @Override
  public Page<CommentResponse> getTaskComments(Long id, Pageable pageable) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.TASK_ID_NULL);
    }

    Task task = taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.TASK_NOT_FOUND, id)));

    return commentRepository.findCommentsByTask(task, pageable).map(commentMapper::toDTO);
  }

  @Override
  public CommentResponse addCommentToTask(Long id, CommentRequest commentRequest) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.TASK_ID_NULL);
    } else if (!taskRepository.existsById(id)) {
      throw new EntityNotFoundException(String.format(Constants.TASK_NOT_FOUND, id));
    } else if (commentRequest == null) {
      throw new InvalidArgumentException(Constants.COMMENT_REQUEST_NULL);
    }

    Comment comment = commentMapper.toEntity(id, commentRequest);
    if (!authUtil.canCreateComment(comment)) {
      throw new AccessDeniedException(Constants.CANNOT_CREATE_COMMENT);
    }

    commentRepository.save(comment);
    return commentMapper.toDTO(comment);
  }
}
