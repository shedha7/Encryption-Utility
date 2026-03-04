package in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.detail;

import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentResponseDTO;
import java.util.List;

public record AppDetailResponseDTO(
            String appId,
            String appName,
            String description,
            String scheme,
            List<EnvironmentResponseDTO> environments

    ){}

