package com.fmi.agile.planner.util;

import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.Project;
import com.fmi.agile.planner.domain.Task;
import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.exception.EntityNotFoundException;
import com.fmi.agile.planner.repository.ProjectRepository;
import com.fmi.agile.planner.repository.TaskRepository;
import com.fmi.agile.planner.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class IDResolver {
  private final UserRepository userRepository;
  private final TaskRepository taskRepository;
  private final ProjectRepository projectRepository;

  public User resolveUser(Long id) {
    return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.USER_NOT_FOUND, id)));
  }

  public Task resolveTask(Long id) {
    return taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.TASK_NOT_FOUND, id)));
  }

  public Project resolveProject(Long id) {
    return projectRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.PROJECT_NOT_FOUND, id)));
  }
}
