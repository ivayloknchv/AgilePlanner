package com.fmi.agile.planner.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.fmi.agile.planner.dto.user.UserAdminRequest;
import com.fmi.agile.planner.dto.user.UserResponse;

public interface AdminService {
  Page<UserResponse> getPendingUsers(Pageable pageable);

  UserResponse createUser(UserAdminRequest userRequest);

  UserResponse updateUser(Long id, UserAdminRequest userRequest);

  UserResponse activateUser(Long id);

  UserResponse deactivateUser(Long id);
}
