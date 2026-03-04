package in.hatio.encryptionutilityapp.api_v1.crypto.decryptDTO;

import jakarta.validation.constraints.NotBlank;

public record DecryptRequestDTO(
        @NotBlank(message = "APPLICATION_ID_MANDATORY")
        String appId,

        @NotBlank(message = "ENVIRONMENT_ID_MANDATORY")
        String envId,

        @NotBlank(message = "PAYLOAD_MANDATORY")
        String encryptedData) {
}