package com.fmi.agile.planner.init;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.repository.UserRepository;
import com.fmi.agile.planner.util.Constants;
import com.fmi.agile.planner.vo.UserRole;
import com.fmi.agile.planner.vo.UserStatus;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DefaultAdminInitializer implements CommandLineRunner {

  private final UserRepository userRepository;

  private final PasswordEncoder passwordEncoder;

  @Value("${agile.planner.default.admin.password}")
  private String defaultAdminPassword;

  @Override
  public void run(String... args) {
    if (userRepository.existsByUsername(Constants.DEFAULT_ADMIN_USERNAME)) {
      return;
    }

    User administrator = User.builder()
        .firstName(Constants.DEFAULT_ADMIN_NAME)
        .lastName(Constants.DEFAULT_ADMIN_NAME)
        .username(Constants.DEFAULT_ADMIN_USERNAME)
        .role(UserRole.ADMIN)
        .password(passwordEncoder.encode(defaultAdminPassword))
        .status(UserStatus.ACTIVE)
        .build();

    userRepository.save(administrator);
  }
}
