package in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
        @NotBlank(message="USERNAME_MANDATORY")
        String username,
        @NotBlank(message="PASSWORD_MANDATORY")
        String password
) {
}
