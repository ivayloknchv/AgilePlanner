package com.fmi.agile.planner.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.vo.UserStatus;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByUsername(String username);

  List<User> findByStatus(UserStatus status);

  boolean existsByUsername(String username);
}
