package com.fmi.agile.planner.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fmi.agile.planner.domain.Comment;
import com.fmi.agile.planner.domain.Task;

public interface CommentRepository extends JpaRepository<Comment, Long> {
  List<Comment> findCommentsByTask(Task task);

  Page<Comment> findCommentsByTask(Task task, Pageable pageable);
}