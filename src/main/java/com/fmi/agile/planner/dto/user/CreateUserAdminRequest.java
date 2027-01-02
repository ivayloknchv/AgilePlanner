package com.fmi.agile.planner.dto.user;

import com.fmi.agile.planner.vo.UserRole;
import com.fmi.agile.planner.vo.UserStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateUserAdminRequest(
    @NotBlank(message = "First name cannot be null or blank.") @Size(max = 32, message = "First name must be maximum 32 characters long.") String firstName,
    @NotBlank(message = "Last name cannot be null or blank.") @Size(max = 32, message = "Last name must be maximum 32 characters long.") String lastName,
    @NotBlank(message = "Username cannot be null or blank.") @Pattern(regexp = "^[a-zA-Z0-9._-]+$", message = "Username must consist of alphanumeric characters, underscores (_), hyphens (-) and dots (.).") @Size(max = 32, message = "Username must be maximum 32 characters long.") String username,
    @NotBlank(message = "Password cannot be null or blank.") @Pattern(regexp = "^(?=.*\\d)(?=.*[^a-zA-Z0-9]).{8,64}$", message = "Password must contain at least one digit and one special symbol.") @Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters long.") String password,
    @NotNull(message = "Role cannot be null.") UserRole role,
    @NotNull(message = "User status cannot be null.") UserStatus status) {
}
