package com.fmi.agile.planner.mapper;

import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.Comment;
import com.fmi.agile.planner.dto.comment.CommentRequest;
import com.fmi.agile.planner.dto.comment.CommentResponse;
import com.fmi.agile.planner.dto.user.UserData;
import com.fmi.agile.planner.util.AuthUtil;
import com.fmi.agile.planner.util.IDResolver;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CommentMapper {
  private final AuthUtil authUtil;
  private final IDResolver idResolver;

  public Comment toEntity(Long taskId, CommentRequest commentRequest) {
    return Comment.builder()
        .task(idResolver.resolveTask(taskId))
        .user(authUtil.getLoggedUser())
        .content(commentRequest.content())
        .build();
  }

  public Comment updateCommentEntity(Comment comment, CommentRequest commentRequest) {
    comment.setContent(commentRequest.content());
    return comment;
  }

  public CommentResponse toDTO(Comment comment) {
    return new CommentResponse(
        comment.getId(),
        comment.getTask().getId(),
        new UserData(comment.getUser().getId(), comment.getUser().getUsername()),
        comment.getContent(),
        comment.getCreatedAt(),
        comment.getModifiedAt());
  }

}
