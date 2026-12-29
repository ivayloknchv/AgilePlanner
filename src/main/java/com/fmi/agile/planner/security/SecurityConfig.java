package com.fmi.agile.planner.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

  private final UserDetailsService userDetailsService;

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .csrf(AbstractHttpConfigurer::disable)
        .formLogin(httpForm -> {
          httpForm.loginPage("/login").permitAll();
          httpForm.defaultSuccessUrl("/index");
        })
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("api/v1/admin").hasRole("ADMIN")
            .requestMatchers(HttpMethod.POST, "api/v1/projects").hasAnyRole("PROJECT_MANAGER")
            .requestMatchers(HttpMethod.PUT, "api/v1/projects").hasAnyRole("PROJECT_MANAGER")
        ).userDetailsService(userDetailsService)
        .httpBasic(Customizer.withDefaults());

    return http.build();
  }
}
