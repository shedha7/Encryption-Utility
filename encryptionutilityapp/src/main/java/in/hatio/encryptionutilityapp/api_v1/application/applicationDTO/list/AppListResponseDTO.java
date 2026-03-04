package in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.list;

import java.util.List;

public record AppListResponseDTO(
            List<AppListDTO> applications
    ) {}
