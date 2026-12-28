package com.fmi.agile.planner.service.impl;

import org.springframework.stereotype.Service;

import com.fmi.agile.planner.domain.Comment;
import com.fmi.agile.planner.dto.comment.CommentRequest;
import com.fmi.agile.planner.dto.comment.CommentResponse;
import com.fmi.agile.planner.exception.EntityNotFoundException;
import com.fmi.agile.planner.exception.InvalidActionException;
import com.fmi.agile.planner.exception.InvalidArgumentException;
import com.fmi.agile.planner.mapper.CommentMapper;
import com.fmi.agile.planner.repository.CommentRepository;
import com.fmi.agile.planner.service.CommentService;
import com.fmi.agile.planner.util.AuthUtil;
import com.fmi.agile.planner.util.Constants;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
  private final AuthUtil authUtil;
  private final CommentMapper commentMapper;
  private final CommentRepository commentRepository;

  @Override
  public CommentResponse editComment(Long commentId, CommentRequest commentRequest) {
    if (commentId == null) {
      throw new InvalidArgumentException(Constants.COMMENT_ID_NULL);
    } else if (commentRequest == null) {
      throw new InvalidArgumentException(Constants.COMMENT_REQUEST_NULL);
    }

    Comment comment = commentRepository.findById(commentId).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.COMMENT_NOT_FOUND, commentId)));
    if (!authUtil.canEditComment(comment)) {
      throw new InvalidActionException(Constants.CANNOT_EDIT_COMMENT);
    }

    comment = commentRepository.save(commentMapper.updateCommentEntity(comment, commentRequest));
    return commentMapper.toDTO(comment);
  }

  @Override
  public void deleteComment(Long commentId) {
    if (commentId == null) {
      throw new InvalidArgumentException(Constants.COMMENT_ID_NULL);
    }

    Comment comment = commentRepository.findById(commentId).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.COMMENT_NOT_FOUND, commentId)));
    if (!authUtil.canDeleteComment(comment)) {
      throw new InvalidActionException(Constants.CANNOT_DELETE_COMMENT);
    }

    commentRepository.deleteById(commentId);
  }
}
