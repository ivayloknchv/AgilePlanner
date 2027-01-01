package com.fmi.agile.planner.dto.sprint.summary;

public record SprintSummaryResponse(Long id, Long sprintId, String sprintName, String projectName, int finishedTasks, int unfinishedTasks, int resolvedBugs) {
}
