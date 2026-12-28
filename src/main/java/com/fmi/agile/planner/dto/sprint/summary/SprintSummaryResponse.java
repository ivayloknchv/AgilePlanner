package com.fmi.agile.planner.dto.sprint.summary;

public record SprintSummaryResponse(String sprintName, String projectName, int finishedTasks, int unfinishedTasks, int resolvedBugs, int totalEstimatedEffort) {
}
