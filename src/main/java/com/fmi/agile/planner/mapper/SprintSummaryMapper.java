package com.fmi.agile.planner.mapper;

import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.SprintSummary;
import com.fmi.agile.planner.dto.sprint.summary.SprintSummaryResponse;

@Component
public class SprintSummaryMapper {

  public SprintSummaryResponse toDTO(SprintSummary sprintSummary) {
    return new SprintSummaryResponse(
        sprintSummary.getId(),
        sprintSummary.getSprint().getId(),
        sprintSummary.getSprint().getName(),
        sprintSummary.getProject().getName(),
        sprintSummary.getFinishedTasks(),
        sprintSummary.getUnfinishedTasks(),
        sprintSummary.getResolvedBugs());
  }
}
