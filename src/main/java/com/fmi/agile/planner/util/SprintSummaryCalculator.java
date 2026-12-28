package com.fmi.agile.planner.util;

import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.Sprint;
import com.fmi.agile.planner.domain.SprintSummary;
import com.fmi.agile.planner.domain.Task;
import com.fmi.agile.planner.repository.TaskRepository;
import com.fmi.agile.planner.vo.TaskStatus;
import com.fmi.agile.planner.vo.TaskType;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SprintSummaryCalculator {

  private final TaskRepository taskRepository;

  public SprintSummary calculateSummary(Sprint sprint) {
    List<Task> sprintTasks = taskRepository.findTasksBySprint(sprint);
    return SprintSummary.builder()
        .sprint(sprint)
        .project(sprint.getProject())
        .finishedTasks(countTasksByPredicate(sprintTasks, task -> task.getStatus() == TaskStatus.DONE))
        .unfinishedTasks(countTasksByPredicate(sprintTasks, task -> task.getStatus() != TaskStatus.DONE))
        .resolvedBugs(countTasksByPredicate(sprintTasks, task -> task.getType() == TaskType.BUG && task.getStatus() == TaskStatus.DONE))
        .totalEstimatedEffort(calculateTotalEstimatedEffort(sprintTasks))
        .build();
  }

  private int countTasksByPredicate(List<Task> sprintTasks, Predicate<Task> predicate) {
    return (int) sprintTasks.stream().filter(predicate).count();
  }

  private int calculateTotalEstimatedEffort(List<Task> sprintTasks) {
    return sprintTasks.stream().map(Task::getEstimatedEffort).reduce(0, Integer::sum);
  }
}
