package com.fmi.agile.planner.config.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.exception.EntityNotFoundException;
import com.fmi.agile.planner.exception.InvalidActionException;
import com.fmi.agile.planner.repository.UserRepository;
import com.fmi.agile.planner.util.Constants;
import com.fmi.agile.planner.vo.UserStatus;

@Service
public class CustomUserDetailsService implements UserDetailsService {

  private final UserRepository userRepository;

  @Autowired
  public CustomUserDetailsService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User user = userRepository.findByUsername(username).orElseThrow(() -> new EntityNotFoundException(
        String.format(Constants.USER_WITH_USERNAME_NOT_FOUND, username))
    );

    if (user.getStatus() == UserStatus.DEACTIVATED) {
      throw new InvalidActionException(String.format(Constants.USER_DEACTIVATED, username));
    }

    return new CustomUserDetails(user);
  }
}
