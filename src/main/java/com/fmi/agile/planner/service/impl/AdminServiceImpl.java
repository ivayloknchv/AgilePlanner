package com.fmi.agile.planner.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.dto.user.ChangePasswordAdminRequest;
import com.fmi.agile.planner.dto.user.CreateUserAdminRequest;
import com.fmi.agile.planner.dto.user.UpdateUserAdminRequest;
import com.fmi.agile.planner.dto.user.UserResponse;
import com.fmi.agile.planner.exception.AccessDeniedException;
import com.fmi.agile.planner.exception.DuplicateEntityException;
import com.fmi.agile.planner.exception.EntityNotFoundException;
import com.fmi.agile.planner.exception.InvalidArgumentException;
import com.fmi.agile.planner.mapper.UserMapper;
import com.fmi.agile.planner.repository.UserRepository;
import com.fmi.agile.planner.service.AdminService;
import com.fmi.agile.planner.util.AuthUtil;
import com.fmi.agile.planner.util.Constants;
import com.fmi.agile.planner.vo.UserStatus;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {
  private final AuthUtil authUtil;
  private final UserMapper userMapper;
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  @Override
  public Page<UserResponse> getPendingUsers(Pageable pageable) {
    return userRepository.findByStatus(UserStatus.PENDING, pageable).map(userMapper::toDTO);
  }

  @Override
  public UserResponse createUser(CreateUserAdminRequest userRequest) {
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
  public UserResponse updateUser(Long id, UpdateUserAdminRequest userRequest) {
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
  public UserResponse changePassword(Long id, ChangePasswordAdminRequest changePasswordRequest) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.USER_ID_NULL);
    } else if (changePasswordRequest == null) {
      throw new InvalidArgumentException(Constants.CHANGE_PASSWORD_REQUEST_NULL);
    }

    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.USER_NOT_FOUND, id)));
    if (!authUtil.canEditUser(user)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_USER);
    }

    user.setPassword(passwordEncoder.encode(changePasswordRequest.newPassword()));
    return userMapper.toDTO(userRepository.save(user));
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
      throw new AccessDeniedException(Constants.CANNOT_EDIT_USER);
    }

    user.setStatus(targetStatus);
    return userMapper.toDTO(userRepository.save(user));
  }
}
