package com.fmi.agile.planner.service;

import java.util.List;

import com.fmi.agile.planner.dto.user.UserRequest;
import com.fmi.agile.planner.dto.user.UserResponse;

public interface UserService {

  List<UserResponse> getUsers();

  UserResponse getUserByUsername(String username);

  UserResponse getUserById(Long id);

  UserResponse crateUser(UserRequest userRequest);

  UserResponse updateUser(Long id, UserRequest userRequest);

  List<UserResponse> getPendingUsers();

  UserResponse activateUser(Long id);

  UserResponse deactivateUser(Long id);
}
