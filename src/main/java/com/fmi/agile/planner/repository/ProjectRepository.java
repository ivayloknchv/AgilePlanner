package com.fmi.agile.planner.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fmi.agile.planner.domain.Project;
import com.fmi.agile.planner.domain.User;

public interface ProjectRepository extends JpaRepository<Project, Long> {
  boolean existsByName(String name);

  List<Project> findByLead(User user);

  @Query("SELECT p FROM Project p JOIN p.members m WHERE m = :user")
  List<Project> findByMember(@Param("user") User user);
}
