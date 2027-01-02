package com.fmi.agile.planner.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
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

import com.fmi.agile.planner.dto.PaginatedResponse;
import com.fmi.agile.planner.dto.user.ChangePasswordAdminRequest;
import com.fmi.agile.planner.dto.user.CreateUserAdminRequest;
import com.fmi.agile.planner.dto.user.UpdateUserAdminRequest;
import com.fmi.agile.planner.dto.user.UserResponse;
import com.fmi.agile.planner.service.AdminService;
import com.fmi.agile.planner.util.PaginationUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

  private final AdminService adminService;

  private final PaginationUtil paginationUtil;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<UserResponse> createUser(@Valid @RequestBody CreateUserAdminRequest userRequest) {
    UserResponse userResponse = adminService.createUser(userRequest);
    return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentContextPath().path("/api/v1/users/{id}").buildAndExpand(userResponse.id()).toUri()).body(userResponse);
  }

  @PutMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @Valid @RequestBody UpdateUserAdminRequest userRequest) {
    return ResponseEntity.ok(adminService.updateUser(id, userRequest));
  }

  @PutMapping("/{id}/password")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<UserResponse> changePassword(@PathVariable Long id, @Valid @RequestBody ChangePasswordAdminRequest changePasswordRequest) {
    return ResponseEntity.ok(adminService.changePassword(id, changePasswordRequest));
  }

  @GetMapping("/pending")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<PaginatedResponse<UserResponse>> getPendingUsers(@PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
    return ResponseEntity.ok(paginationUtil.buildPaginatedResponse(adminService.getPendingUsers(pageable)));
  }

  @PutMapping("/activate/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<UserResponse> activateUsers(@PathVariable Long id) {
    return ResponseEntity.ok(adminService.activateUser(id));
  }

  @PutMapping("/deactivate/{id}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<UserResponse> deactivateUsers(@PathVariable Long id) {
    return ResponseEntity.ok(adminService.deactivateUser(id));
  }

}
