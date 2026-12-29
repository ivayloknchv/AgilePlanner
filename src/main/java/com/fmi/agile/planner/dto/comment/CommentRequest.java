package com.fmi.agile.planner.dto.comment;

import jakarta.validation.constraints.NotBlank;

public record CommentRequest(
    @NotBlank(message = "Comment content cannot be null or blank.") String content) {
}
