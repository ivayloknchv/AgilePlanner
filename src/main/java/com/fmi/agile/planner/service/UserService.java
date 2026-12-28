package com.fmi.agile.planner.service;

import java.util.List;

import com.fmi.agile.planner.dto.user.UserRequest;
import com.fmi.agile.planner.dto.user.UserResponse;

public interface UserService {
  List<UserResponse> getUsers();

  UserResponse getUser(Long id);

  UserResponse updateUser(Long id, UserRequest userRequest);
}
