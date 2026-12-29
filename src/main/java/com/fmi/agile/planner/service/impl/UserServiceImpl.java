package com.fmi.agile.planner.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.dto.user.UserRequest;
import com.fmi.agile.planner.dto.user.UserResponse;
import com.fmi.agile.planner.exception.DuplicateEntityException;
import com.fmi.agile.planner.exception.EntityNotFoundException;
import com.fmi.agile.planner.exception.InvalidActionException;
import com.fmi.agile.planner.exception.InvalidArgumentException;
import com.fmi.agile.planner.mapper.UserMapper;
import com.fmi.agile.planner.repository.UserRepository;
import com.fmi.agile.planner.service.UserService;
import com.fmi.agile.planner.util.AuthUtil;
import com.fmi.agile.planner.util.Constants;
import com.fmi.agile.planner.vo.UserStatus;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
  private final AuthUtil authUtil;
  private final UserMapper userMapper;
  private final UserRepository userRepository;

  @Override
  public List<UserResponse> getUsers() {
    return userRepository.findAll().stream().map(userMapper::toDTO).toList();
  }

  @Override
  public UserResponse getUserByUsername(String username) {
    if (username == null || username.isBlank()) {
      throw new InvalidArgumentException(Constants.USERNAME_NULL_OR_BLANK);
    }

    return userRepository.findByUsername(username).map(userMapper::toDTO).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.USER_WITH_USERNAME_NOT_FOUND, username)));
  }

  @Override
  public UserResponse getUserById(Long id) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.USER_ID_NULL);
    }

    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.USER_NOT_FOUND, id)));
    return userMapper.toDTO(user);
  }

  @Override
  public UserResponse crateUser(UserRequest userRequest) {
    if (userRequest == null) {
      throw new InvalidArgumentException(Constants.USER_REQUEST_NULL);
    } else if (!authUtil.canCreateUser()) {
      throw new InvalidActionException(Constants.CANNOT_CREATE_USER);
    } else if (userRepository.existsByUsername(userRequest.username())) {
      throw new DuplicateEntityException(String.format(Constants.USER_ALREADY_EXISTS, userRequest.username()));
    }

    User user = userMapper.toEntity(userRequest);
    userRepository.save(user);
    return userMapper.toDTO(user);
  }

  @Override
  public UserResponse updateUser(Long id, UserRequest userRequest) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.USER_ID_NULL);
    } else if (userRequest == null) {
      throw new InvalidArgumentException(Constants.USER_REQUEST_NULL);
    }

    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.USER_NOT_FOUND, id)));
    if (!authUtil.canEditUser(user)) {
      throw new InvalidActionException(Constants.CANNOT_EDIT_USER);
    } else if (!user.getUsername().equals(userRequest.username()) && userRepository.existsByUsername(userRequest.username())) {
      throw new DuplicateEntityException(String.format(Constants.USER_ALREADY_EXISTS, userRequest.username()));
    }

    userRepository.save(userMapper.updateUserEntity(user, userRequest));
    return userMapper.toDTO(user);
  }

  @Override
  public List<UserResponse> getPendingUsers() {
    return userRepository.findByStatus(UserStatus.PENDING).stream().map(userMapper::toDTO).toList();
  }

  @Override
  public UserResponse activateUser(Long id) {
    return updateUserStatus(id, UserStatus.ACTIVE);
  }

  @Override
  public UserResponse deactivateUser(Long id) {
    return updateUserStatus(id, UserStatus.DEACTIVATED);
  }

  private UserResponse updateUserStatus(Long id, UserStatus targetStatus) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.USER_ID_NULL);
    }

    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.USER_NOT_FOUND, id)));
    if (!authUtil.canEditUser(user)) {
      throw new InvalidActionException(Constants.CANNOT_EDIT_USER);
    }

    user.setStatus(targetStatus);
    return userMapper.toDTO(userRepository.save(user));
  }
}
