package in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create;

import jakarta.validation.constraints.NotBlank;

public record AppCreateRequestDTO(

        @NotBlank(message = "APPLICATION_ERROR")
        String appName,
        String description,
        String scheme


) {}