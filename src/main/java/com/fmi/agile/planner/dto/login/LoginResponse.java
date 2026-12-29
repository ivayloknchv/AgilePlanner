package com.fmi.agile.planner.dto.login;

import com.fmi.agile.planner.dto.user.UserResponse;

public record LoginResponse(UserResponse user, String jwtToken) {
}
