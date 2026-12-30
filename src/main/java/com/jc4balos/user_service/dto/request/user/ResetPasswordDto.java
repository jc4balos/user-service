package com.jc4balos.user_service.dto.request.user;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResetPasswordDto {

    @NotEmpty(message = "New Password is required")
    @Size(min = 8, max = 72, message = "New Password must be 8 to 72 characters")
    private String newPassword;

    @NotEmpty(message = "Please re-enter the new password")
    private String confirmNewPassword;
}
