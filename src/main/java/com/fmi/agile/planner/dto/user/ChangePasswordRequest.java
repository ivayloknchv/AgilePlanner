package com.fmi.agile.planner.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ChangePasswordRequest(
    @NotBlank(message = "Current password cannot be null or blank.") @Pattern(regexp = "^(?=.*\\d)(?=.*[^a-zA-Z0-9]).{8,64}$", message = "Current password must contain at least one digit and one special symbol.") @Size(min = 8, max = 64, message = "Current password must be between 8 and 64 characters long.") String currentPassword,
    @NotBlank(message = "New password cannot be null or blank.") @Pattern(regexp = "^(?=.*\\d)(?=.*[^a-zA-Z0-9]).{8,64}$", message = "New password must contain at least one digit and one special symbol.") @Size(min = 8, max = 64, message = "New password must be between 8 and 64 characters long.") String newPassword) {
}
