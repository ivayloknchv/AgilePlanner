package com.fmi.agile.planner.service;

import java.util.List;

import com.fmi.agile.planner.dto.user.UserResponse;

public interface AdminService {
  List<UserResponse> getPendingUsers();

  UserResponse activateUser(Long id);

  UserResponse deactivateUser(Long id);
}
