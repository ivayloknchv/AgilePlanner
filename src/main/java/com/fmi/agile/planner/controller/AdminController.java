package com.fmi.agile.planner.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fmi.agile.planner.dto.user.UserResponse;
import com.fmi.agile.planner.service.AdminService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

  private final AdminService adminService;

  @GetMapping("/pending")
  public ResponseEntity<List<UserResponse>> getPendingUsers() {
    return ResponseEntity.ok(adminService.getPendingUsers());
  }

  @PostMapping("/activate/{id}")
  public ResponseEntity<UserResponse> activateUsers(@PathVariable Long id) {
    return ResponseEntity.ok(adminService.activateUser(id));
  }

  @PostMapping("/deactivate/{id}")
  public ResponseEntity<UserResponse> deactivateUsers(@PathVariable Long id) {
    return ResponseEntity.ok(adminService.deactivateUser(id));
  }

}
