package com.fmi.agile.planner.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fmi.agile.planner.dto.user.UserRequest;
import com.fmi.agile.planner.dto.user.UserResponse;
import com.fmi.agile.planner.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

  private final UserService userService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest userRequest) {
    UserResponse userResponse = userService.crateUser(userRequest);
    return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentContextPath().path("/api/v1/users/{id}").buildAndExpand(userResponse.id()).toUri()).body(userResponse);
  }

  @PutMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequest userRequest) {
    return ResponseEntity.ok(userService.updateUser(id, userRequest));
  }

  @GetMapping("/pending")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<List<UserResponse>> getPendingUsers() {
    return ResponseEntity.ok(userService.getPendingUsers());
  }

  @PostMapping("/activate/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<UserResponse> activateUsers(@PathVariable Long id) {
    return ResponseEntity.ok(userService.activateUser(id));
  }

  @PostMapping("/deactivate/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<UserResponse> deactivateUsers(@PathVariable Long id) {
    return ResponseEntity.ok(userService.deactivateUser(id));
  }

}
