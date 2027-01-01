package com.fmi.agile.planner.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fmi.agile.planner.domain.Project;
import com.fmi.agile.planner.domain.Sprint;
import com.fmi.agile.planner.domain.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
  List<Task> findTasksByProject(Project project);

  Page<Task> findTasksByProject(Project project, Pageable pageable);

  @Query("SELECT t FROM Task t JOIN t.sprints s WHERE s = :sprint")
  List<Task> findTasksBySprint(@Param("sprint") Sprint sprint);

  @Query("SELECT t FROM Task t JOIN t.sprints s WHERE s = :sprint")
  Page<Task> findTasksBySprint(@Param("sprint") Sprint sprint, Pageable pageagle);
}
