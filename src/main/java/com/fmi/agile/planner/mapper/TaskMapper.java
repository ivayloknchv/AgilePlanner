package com.fmi.agile.planner.mapper;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.Sprint;
import com.fmi.agile.planner.domain.Task;
import com.fmi.agile.planner.dto.task.TaskRequest;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.repository.CommentRepository;
import com.fmi.agile.planner.util.IDResolver;
import com.fmi.agile.planner.vo.TaskStatus;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TaskMapper {
  private final IDResolver idResolver;
  private final UserMapper userMapper;
  private final ProjectMapper projectMapper;
  private final CommentRepository commentRepository;
  private final CommentMapper commentMapper;

  public Task toEntity(TaskRequest taskRequest) {
    return Task.builder()
        .title(taskRequest.title())
        .type(taskRequest.type())
        .priority(taskRequest.priority())
        .description(taskRequest.description())
        .project(idResolver.resolveProject(taskRequest.projectId()))
        .reporter(idResolver.resolveUser(taskRequest.reporterId()))
        .assignee(idResolver.resolveUser(taskRequest.assigneeId()))
        .estimatedEffort(Optional.ofNullable(taskRequest.estimatedEffort()).orElse(0))
        .status(TaskStatus.TO_DO)
        .build();
  }

  public Task updateTaskEntity(Task task, TaskRequest taskRequest) {
    task.setTitle(taskRequest.title());
    task.setType(taskRequest.type());
    task.setPriority(taskRequest.priority());
    task.setDescription(taskRequest.description());
    task.setProject(idResolver.resolveProject(taskRequest.projectId()));
    task.setReporter(idResolver.resolveUser(taskRequest.reporterId()));
    task.setAssignee(idResolver.resolveUser(taskRequest.assigneeId()));
    task.setEstimatedEffort(Optional.ofNullable(taskRequest.estimatedEffort()).orElse(0));

    return task;
  }

  public TaskResponse toDTO(Task task) {
    return new TaskResponse(
        task.getId(),
        task.getTitle(),
        task.getType(),
        task.getPriority(),
        task.getDescription(),
        projectMapper.toProjectInfo(task.getProject()),
        task.getSprints().stream().map(Sprint::getName).toList(),
        userMapper.toUserData(task.getReporter()),
        userMapper.toUserData(task.getAssignee()),
        task.getEstimatedEffort(),
        task.getStatus(),
        commentRepository.findCommentsByTask(task).stream().map(commentMapper::toDTO).toList(),
        task.getCreatedAt(),
        task.getModifiedAt()
    );
  }
}
