package com.fmi.agile.planner.dto.user;

import com.fmi.agile.planner.vo.UserRole;

public record UserRegisterRequest(String firstName, String lastName, String username, String email, String password, UserRole role) {
}
