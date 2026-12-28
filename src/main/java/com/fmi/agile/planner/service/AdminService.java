package com.fmi.agile.planner.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.dto.user.UserResponse;
import com.fmi.agile.planner.exception.EntityNotFoundException;
import com.fmi.agile.planner.exception.InvalidActionException;
import com.fmi.agile.planner.exception.InvalidArgumentException;
import com.fmi.agile.planner.mapper.UserMapper;
import com.fmi.agile.planner.repository.UserRepository;
import com.fmi.agile.planner.util.Constants;
import com.fmi.agile.planner.vo.UserRole;
import com.fmi.agile.planner.vo.UserStatus;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminService {
  private final UserMapper userMapper;
  private final UserRepository userRepository;

  public List<UserResponse> getPendingUsers() {
    return userRepository.findByStatus(UserStatus.PENDING).stream().map(userMapper::toDTO).toList();
  }

  public UserResponse activateUser(Long id) {
    return updateUserStatus(id, UserStatus.ACTIVE);
  }

  public UserResponse deactivateUser(Long id) {
    return updateUserStatus(id, UserStatus.DEACTIVATED);
  }

  private UserResponse updateUserStatus(Long id, UserStatus targetStatus) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.USER_ID_NULL);
    }

    User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.USER_NOT_FOUND, id)));
    if (user.getRole() == UserRole.ADMIN) {
      throw new InvalidActionException(String.format(Constants.USER_CANNOT_BE_MODIFIED, id));
    }

    user.setStatus(targetStatus);
    return userMapper.toDTO(userRepository.save(user));
  }
}
