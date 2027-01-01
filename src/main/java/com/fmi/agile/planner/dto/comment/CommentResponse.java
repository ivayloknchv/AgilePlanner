package com.fmi.agile.planner.dto.comment;

import java.time.LocalDateTime;

import com.fmi.agile.planner.dto.user.UserData;

public record CommentResponse(
    Long commentId, Long taskId, UserData user, String content, LocalDateTime createdAt, LocalDateTime modifiedAt) {
}
