package com.fmi.agile.planner.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.firewall.HttpFirewall;
import org.springframework.security.web.firewall.StrictHttpFirewall;

import com.fmi.agile.planner.config.jwt.JwtAuthenticationEntryPoint;
import com.fmi.agile.planner.config.jwt.JwtRequestFilter;
import com.fmi.agile.planner.vo.UserRole;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

  private final UserDetailsService userDetailsService;

  private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

  private final JwtRequestFilter jwtRequestFilter;

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.csrf(AbstractHttpConfigurer::disable)
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/api/v1/auth/login", "/api/v1/auth/register").permitAll()
            .requestMatchers("/api/v1/admin", "/api/v1/admin/**").hasRole(UserRole.ADMIN.name())
            .requestMatchers("/api/v1/comments/", "/api/v1/comments/**").authenticated()
            .requestMatchers(HttpMethod.GET, "/api/v1/projects", "/api/v1/projects/**").authenticated()
            .requestMatchers(HttpMethod.POST, "/api/v1/projects", "/api/v1/projects/**").hasAnyRole(UserRole.ADMIN.name(), UserRole.PROJECT_MANAGER.name())
            .requestMatchers(HttpMethod.PUT, "/api/v1/projects", "/api/v1/projects/**").hasAnyRole(UserRole.ADMIN.name(), UserRole.PROJECT_MANAGER.name())
            .requestMatchers(HttpMethod.GET, "/api/v1/sprints", "/api/v1/sprints/**").authenticated()
            .requestMatchers(HttpMethod.PUT, "/api/v1/sprints/*/tasks").authenticated()
            .requestMatchers(HttpMethod.DELETE, "/api/v1/sprints/*/tasks").authenticated()
            .requestMatchers(HttpMethod.POST, "/api/v1/sprints", "/api/v1/sprints/**").hasAnyRole(UserRole.ADMIN.name(), UserRole.PROJECT_MANAGER.name())
            .requestMatchers(HttpMethod.PUT, "/api/v1/sprints", "/api/v1/sprints/**").hasAnyRole(UserRole.ADMIN.name(), UserRole.PROJECT_MANAGER.name())
            .requestMatchers(HttpMethod.DELETE, "/api/v1/tasks/**").hasAnyRole(UserRole.ADMIN.name(), UserRole.PROJECT_MANAGER.name())
            .requestMatchers(HttpMethod.DELETE, "/api/v1/tasks", "/api/v1/tasks/**").hasAnyRole(UserRole.ADMIN.name(), UserRole.PROJECT_MANAGER.name())
            .requestMatchers("/api/v1/tasks", "/api/v1/tasks/**").authenticated()
            .requestMatchers("/api/v1/users", "/api/v1/users/**").authenticated()
        ).sessionManagement(sessionManagement ->
            sessionManagement
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        ).exceptionHandling(exceptionHandling ->
            exceptionHandling.authenticationEntryPoint(jwtAuthenticationEntryPoint)
        ).userDetailsService(userDetailsService);

    http.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);
    return http.build();
  }

  @Bean
  public AuthenticationManager authManager(HttpSecurity http, UserDetailsService userDetailsService) throws Exception {
    AuthenticationManagerBuilder authManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
    http.getSharedObject(AuthenticationManagerBuilder.class)
        .userDetailsService(userDetailsService)
        .passwordEncoder(passwordEncoder());
    return authManagerBuilder.build();
  }

  @Bean
  public HttpFirewall getHttpFirewall() {
    StrictHttpFirewall strictHttpFirewall = new StrictHttpFirewall();
    strictHttpFirewall.setAllowSemicolon(true);
    return strictHttpFirewall;
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
}
