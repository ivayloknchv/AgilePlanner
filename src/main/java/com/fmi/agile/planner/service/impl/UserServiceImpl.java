package com.fmi.agile.planner.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.dto.user.ChangePasswordRequest;
import com.fmi.agile.planner.dto.user.CreateUserRequest;
import com.fmi.agile.planner.dto.user.UpdateUserRequest;
import com.fmi.agile.planner.dto.user.UserResponse;
import com.fmi.agile.planner.exception.AccessDeniedException;
import com.fmi.agile.planner.exception.DuplicateEntityException;
import com.fmi.agile.planner.exception.EntityNotFoundException;
import com.fmi.agile.planner.exception.InvalidArgumentException;
import com.fmi.agile.planner.mapper.UserMapper;
import com.fmi.agile.planner.repository.UserRepository;
import com.fmi.agile.planner.service.UserService;
import com.fmi.agile.planner.util.AuthUtil;
import com.fmi.agile.planner.util.Constants;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
  private final AuthUtil authUtil;
  private final UserMapper userMapper;
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  @Override
  public Page<UserResponse> getUsers(Pageable pageable) {
    return userRepository.findAll(pageable).map(userMapper::toDTO);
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
  public UserResponse crateUser(CreateUserRequest userRequest) {
    if (userRequest == null) {
      throw new InvalidArgumentException(Constants.USER_REQUEST_NULL);
    } else if (!authUtil.canCreateUser()) {
      throw new AccessDeniedException(Constants.CANNOT_CREATE_USER);
    } else if (userRepository.existsByUsername(userRequest.username())) {
      throw new DuplicateEntityException(String.format(Constants.USER_ALREADY_EXISTS, userRequest.username()));
    }

    User user = userMapper.toEntity(userRequest);
    userRepository.save(user);
    return userMapper.toDTO(user);
  }

  @Override
  public UserResponse updateUser(Long id, UpdateUserRequest userRequest) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.USER_ID_NULL);
    } else if (userRequest == null) {
      throw new InvalidArgumentException(Constants.USER_REQUEST_NULL);
    }

    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.USER_NOT_FOUND, id)));
    if (!authUtil.canEditUser(user)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_USER);
    } else if (!user.getUsername().equals(userRequest.username()) && userRepository.existsByUsername(userRequest.username())) {
      throw new DuplicateEntityException(String.format(Constants.USER_ALREADY_EXISTS, userRequest.username()));
    }

    userRepository.save(userMapper.updateUserEntity(user, userRequest));
    return userMapper.toDTO(user);
  }

  @Override
  public UserResponse changePassword(Long id, ChangePasswordRequest changePasswordRequest) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.USER_ID_NULL);
    } else if (changePasswordRequest == null) {
      throw new InvalidArgumentException(Constants.CHANGE_PASSWORD_REQUEST_NULL);
    }

    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.USER_NOT_FOUND, id)));
    if (!authUtil.canEditUser(user)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_USER);
    } else if (!passwordEncoder.matches(changePasswordRequest.currentPassword(), user.getPassword())) {
      throw new InvalidArgumentException(Constants.PASSWORDS_DO_NOT_MATCH);
    }

    user.setPassword(passwordEncoder.encode(changePasswordRequest.newPassword()));
    return userMapper.toDTO(userRepository.save(user));
  }
}
