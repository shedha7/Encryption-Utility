package in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register;

import jakarta.validation.constraints.NotBlank;

public record RegisterRequestDTO(
        @NotBlank(message = "USERNAME_MANDATORY")
        String username,

        @NotBlank(message = "EMAIL_MANDATORY")
        String email,

        @NotBlank(message = "PASSWORD_MANDATORY")
        String password
) {
}
