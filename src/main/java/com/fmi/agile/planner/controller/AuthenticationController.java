package com.fmi.agile.planner.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fmi.agile.planner.dto.login.LoginRequest;
import com.fmi.agile.planner.dto.login.LoginResponse;
import com.fmi.agile.planner.dto.user.CreateUserRequest;
import com.fmi.agile.planner.dto.user.UserResponse;
import com.fmi.agile.planner.exception.InvalidActionException;
import com.fmi.agile.planner.security.jwt.JwtUtil;
import com.fmi.agile.planner.service.UserService;
import com.fmi.agile.planner.util.Constants;
import com.fmi.agile.planner.vo.UserRole;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

  private final UserService userService;
  private final AuthenticationManager authenticationManager;
  private final JwtUtil jwtUtil;

  @PostMapping("/register")
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<UserResponse> register(@Valid @RequestBody CreateUserRequest createUserRequest) {
    if (createUserRequest.role().equals(UserRole.ADMIN)) {
      throw new InvalidActionException(Constants.CANNOT_SELF_REGISTER_AS_ADMIN);
    }

    UserResponse userResponse = userService.crateUser(createUserRequest);
    return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentContextPath().path("/api/v1/users/{id}").buildAndExpand(userResponse.id()).toUri()).body(userResponse);
  }

  @PostMapping("/login")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
    authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.username(), loginRequest.password()));

    UserResponse userResponse = userService.getUserByUsername(loginRequest.username());
    String jwtToken = jwtUtil.generateToken(loginRequest.username());
    LoginResponse loginResponse = new LoginResponse(userResponse, jwtToken);
    return ResponseEntity.ok(loginResponse);
  }
}
