package com.fmi.agile.planner.dto.comment;

import jakarta.validation.constraints.NotNull;

public record CommentRequest(
    @NotNull(message = "Comment content cannot be null or blank.") String content) {
}
