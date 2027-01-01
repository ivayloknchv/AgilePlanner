package com.fmi.agile.planner.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fmi.agile.planner.domain.Project;
import com.fmi.agile.planner.domain.Sprint;
import com.fmi.agile.planner.vo.SprintStatus;

public interface SprintRepository extends JpaRepository<Sprint, Long> {
  List<Sprint> getSprintsByProjectAndStatus(Project project, SprintStatus status);

  Page<Sprint> getSprintsByProjectAndStatus(Project project, SprintStatus status, Pageable pageable);
}
