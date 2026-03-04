package in.hatio.encryptionutilityapp.environment;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentResponseDTO;
import in.hatio.encryptionutilityapp.application.ApplicationEntity;

import java.util.List;

public interface EnvironmentService {
    EnvironmentResponseDTO createEnvironment(EnvironmentRequestDTO request, String username) throws GenericException;

    List<EnvironmentEntity> findByApplication(ApplicationEntity application);

    EnvironmentResponseDTO getEnvironment(String envId, String username) throws GenericException;
}
