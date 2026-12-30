package com.fmi.agile.planner.mapper;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.dto.project.ProjectInfo;
import com.fmi.agile.planner.dto.user.CreateUserRequest;
import com.fmi.agile.planner.dto.user.UpdateUserRequest;
import com.fmi.agile.planner.dto.user.UserAdminRequest;
import com.fmi.agile.planner.dto.user.UserResponse;
import com.fmi.agile.planner.repository.ProjectRepository;
import com.fmi.agile.planner.vo.UserStatus;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserMapper {
  private final ProjectRepository projectRepository;
  private final PasswordEncoder passwordEncoder;

  public User toEntity(CreateUserRequest userRegister) {
    return User.builder()
        .firstName(userRegister.firstName())
        .lastName(userRegister.lastName())
        .username(userRegister.username())
        .role(userRegister.role())
        .password(passwordEncoder.encode(userRegister.password()))
        .status(UserStatus.PENDING)
        .build();
  }

  public User toEntity(UserAdminRequest userRegister) {
    return User.builder()
        .firstName(userRegister.firstName())
        .lastName(userRegister.lastName())
        .username(userRegister.username())
        .role(userRegister.role())
        .password(passwordEncoder.encode(userRegister.password()))
        .status(userRegister.status())
        .build();
  }

  public User updateUserEntity(User user, UpdateUserRequest userRequest) {
    user.setFirstName(userRequest.firstName());
    user.setLastName(userRequest.lastName());
    user.setUsername(userRequest.username());
    user.setPassword(passwordEncoder.encode(userRequest.password()));
    return user;
  }

  public User updateUserEntity(User user, UserAdminRequest userRequest) {
    user.setFirstName(userRequest.firstName());
    user.setLastName(userRequest.lastName());
    user.setUsername(userRequest.username());
    user.setRole(userRequest.role());
    user.setPassword(passwordEncoder.encode(userRequest.password()));
    user.setStatus(userRequest.status());
    return user;
  }

  public UserResponse toDTO(User user) {
    return new UserResponse(
        user.getId(),
        user.getFirstName(),
        user.getLastName(),
        user.getUsername(),
        user.getRole(),
        projectRepository.findByLead(user).stream().map(project -> new ProjectInfo(project.getId(), project.getName())).toList(),
        projectRepository.findByMember(user).stream().map(project -> new ProjectInfo(project.getId(), project.getName())).toList(),
        user.getStatus(),
        user.getCreatedAt(),
        user.getModifiedAt());
  }
}
