package com.fmi.agile.planner.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.fmi.agile.planner.dto.user.ChangePasswordRequest;
import com.fmi.agile.planner.dto.user.CreateUserRequest;
import com.fmi.agile.planner.dto.user.UpdateUserRequest;
import com.fmi.agile.planner.dto.user.UserResponse;

public interface UserService {

  Page<UserResponse> getUsers(Pageable pageable);

  UserResponse getUserByUsername(String username);

  UserResponse getUserById(Long id);

  UserResponse crateUser(CreateUserRequest userRequest);

  UserResponse updateUser(Long id, UpdateUserRequest userRequest);

  UserResponse changePassword(Long id, ChangePasswordRequest changePasswordRequest);
}
