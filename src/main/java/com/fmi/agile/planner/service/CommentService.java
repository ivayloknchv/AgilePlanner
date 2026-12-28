package com.fmi.agile.planner.service;

import com.fmi.agile.planner.dto.comment.CommentRequest;
import com.fmi.agile.planner.dto.comment.CommentResponse;

public interface CommentService {
  CommentResponse editComment(Long commentId, CommentRequest commentRequest);

  void deleteComment(Long commentId);
}
