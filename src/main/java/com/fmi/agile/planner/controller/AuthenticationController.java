package com.fmi.agile.planner.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fmi.agile.planner.dto.user.UserRegisterRequest;
import com.fmi.agile.planner.dto.user.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

  @PostMapping("/register")
  public ResponseEntity<UserResponse> registerUser(@RequestBody @Valid UserRegisterRequest userRegisterRequest) {
    return null;
  }
}
