package com.fmi.agile.planner.service;

import java.util.List;

import com.fmi.agile.planner.dto.user.CreateUserRequest;
import com.fmi.agile.planner.dto.user.UpdateUserRequest;
import com.fmi.agile.planner.dto.user.UserResponse;

public interface UserService {

  List<UserResponse> getUsers();

  UserResponse getUserByUsername(String username);

  UserResponse getUserById(Long id);

  UserResponse crateUser(CreateUserRequest userRequest);

  UserResponse updateUser(Long id, UpdateUserRequest userRequest);
}
