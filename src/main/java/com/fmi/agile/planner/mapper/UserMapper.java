package com.fmi.agile.planner.mapper;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.dto.user.UserData;
import com.fmi.agile.planner.dto.user.UserRegisterRequest;
import com.fmi.agile.planner.dto.user.UserRequest;
import com.fmi.agile.planner.dto.user.UserResponse;
import com.fmi.agile.planner.repository.ProjectRepository;
import com.fmi.agile.planner.vo.UserStatus;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserMapper {
  private final ProjectRepository projectRepository;
  private final ProjectMapper projectMapper;
  private final PasswordEncoder passwordEncoder;

  public User toEntity(UserRegisterRequest userRegisterRequest) {
    return User.builder()
        .firstName(userRegisterRequest.firstName())
        .lastName(userRegisterRequest.lastName())
        .username(userRegisterRequest.username())
        .role(userRegisterRequest.role())
        .email(userRegisterRequest.email())
        .password(passwordEncoder.encode(userRegisterRequest.password()))
        .status(UserStatus.PENDING)
        .build();
  }

  public UserData toUserData(User user) {
    return user != null ? new UserData(user.getId(), user.getFirstName(), user.getLastName(), user.getUsername()) : null;
  }

  public User updateUserEntity(User user, UserRequest userRequest) {
    user.setFirstName(userRequest.firstName());
    user.setLastName(userRequest.lastName());
    user.setUsername(userRequest.username());
    user.setEmail(userRequest.email());
    user.setPassword(passwordEncoder.encode(userRequest.password()));
    return user;
  }

  public UserResponse toDTO(User user) {
    return new UserResponse(
        user.getId(),
        user.getFirstName(),
        user.getLastName(),
        user.getUsername(),
        user.getRole(),
        projectRepository.findByLead(user).stream().map(projectMapper::toProjectInfo).toList(),
        projectRepository.findByMember(user).stream().map(projectMapper::toProjectInfo).toList(),
        user.getEmail(),
        user.getCreatedAt(),
        user.getModifiedAt());
  }
}
