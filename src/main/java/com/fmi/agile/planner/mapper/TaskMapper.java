package com.fmi.agile.planner.mapper;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.Sprint;
import com.fmi.agile.planner.domain.Task;
import com.fmi.agile.planner.dto.project.ProjectInfo;
import com.fmi.agile.planner.dto.task.TaskRequest;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.dto.user.UserData;
import com.fmi.agile.planner.repository.CommentRepository;
import com.fmi.agile.planner.util.IDResolver;
import com.fmi.agile.planner.vo.TaskStatus;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TaskMapper {
  private final IDResolver idResolver;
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
        .assignee(Optional.ofNullable(taskRequest.assigneeId()).map(idResolver::resolveUser).orElse(null))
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
    task.setAssignee(Optional.ofNullable(taskRequest.assigneeId()).map(idResolver::resolveUser).orElse(null));

    return task;
  }

  public TaskResponse toDTO(Task task) {
    return new TaskResponse(
        task.getId(),
        task.getTitle(),
        task.getType(),
        task.getPriority(),
        task.getDescription(),
        new ProjectInfo(task.getProject().getId(), task.getProject().getName()),
        Optional.ofNullable(task.getSprints()).map(sprints -> sprints.stream().map(Sprint::getName).toList()).orElse(null),
        new UserData(task.getReporter().getId(), task.getReporter().getUsername()),
        Optional.ofNullable(task.getAssignee()).map(assignee -> new UserData(assignee.getId(), assignee.getUsername())).orElse(null),
        task.getStatus(),
        commentRepository.findCommentsByTask(task).stream().map(commentMapper::toDTO).toList(),
        task.getCreatedAt(),
        task.getModifiedAt()
    );
  }
}
