package com.fmi.agile.planner.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fmi.agile.planner.domain.Project;
import com.fmi.agile.planner.domain.Sprint;
import com.fmi.agile.planner.domain.SprintSummary;

public interface SprintSummaryRepository extends JpaRepository<SprintSummary, Long> {
  Optional<SprintSummary> findBySprint(Sprint sprint);

  List<SprintSummary> findByProject(Project project);

  Page<SprintSummary> findByProject(Project project, Pageable pageable);
}
