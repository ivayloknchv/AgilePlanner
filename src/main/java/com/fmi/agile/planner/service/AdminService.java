package com.fmi.agile.planner.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.fmi.agile.planner.dto.user.ChangePasswordAdminRequest;
import com.fmi.agile.planner.dto.user.CreateUserAdminRequest;
import com.fmi.agile.planner.dto.user.UpdateUserAdminRequest;
import com.fmi.agile.planner.dto.user.UserResponse;

public interface AdminService {
  Page<UserResponse> getPendingUsers(Pageable pageable);

  UserResponse createUser(CreateUserAdminRequest userRequest);

  UserResponse updateUser(Long id, UpdateUserAdminRequest userRequest);

  UserResponse changePassword(Long id, ChangePasswordAdminRequest changePasswordRequest);

  UserResponse activateUser(Long id);

  UserResponse deactivateUser(Long id);
}
