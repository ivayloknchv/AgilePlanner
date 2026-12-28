package com.fmi.agile.planner.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sprint_summary")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SprintSummary {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "sprint_id", nullable = false)
  private Sprint sprint;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "project_id", nullable = false)
  private Project project;

  @Column(name = "finished_tasks", nullable = false)
  private int finishedTasks;

  @Column(name = "unfinished_tasks", nullable = false)
  private int unfinishedTasks;

  @Column(name = "resolved_bugs", nullable = false)
  private int resolvedBugs;

  @Column(name = "total_estimated_effort", nullable = false)
  private int totalEstimatedEffort;
}
