package in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO;

import jakarta.validation.constraints.NotBlank;

public record EnvironmentRequestDTO(
        @NotBlank(message = "ENVIRONMENT_NAME_MANDATORY")
        String envName,

        @NotBlank(message = "APPLICATION_ID_MANDATORY")
        String appId
) {}
