package com.fmi.agile.planner.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.fmi.agile.planner.dto.PaginatedResponse;
import com.fmi.agile.planner.dto.user.ChangePasswordRequest;
import com.fmi.agile.planner.dto.user.UpdateUserRequest;
import com.fmi.agile.planner.dto.user.UserResponse;
import com.fmi.agile.planner.service.UserService;
import com.fmi.agile.planner.util.PaginationUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

  private final UserService service;

  private final PaginationUtil paginationUtil;

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<PaginatedResponse<UserResponse>> getUsers(@PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
    return ResponseEntity.ok(paginationUtil.buildPaginatedResponse(service.getUsers(pageable)));
  }

  @GetMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
    return ResponseEntity.ok(service.getUserById(id));
  }

  @PutMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @Valid @RequestBody UpdateUserRequest userRequest) {
    return ResponseEntity.ok(service.updateUser(id, userRequest));
  }

  @PutMapping("/{id}/password")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<UserResponse> changePassword(@PathVariable Long id, @Valid @RequestBody ChangePasswordRequest changePasswordRequest) {
    return ResponseEntity.ok(service.changePassword(id, changePasswordRequest));
  }
}
