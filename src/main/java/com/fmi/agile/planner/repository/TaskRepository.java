package com.fmi.agile.planner.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fmi.agile.planner.domain.Project;
import com.fmi.agile.planner.domain.Sprint;
import com.fmi.agile.planner.domain.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
  List<Task> findTasksByProject(Project project);

  List<Task> findTasksBySprint(Sprint sprint);
}
