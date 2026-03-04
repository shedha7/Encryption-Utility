package in.hatio.encryptionutilityapp.application;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create.AppCreateRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create.AppCreateResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.detail.AppDetailResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.list.AppListResponseDTO;

import java.util.Optional;

public interface ApplicationService {

    AppCreateResponseDTO createApplication(AppCreateRequestDTO createRequestDTO, String username)throws GenericException;

    AppListResponseDTO getAllApplications(String username) throws GenericException;

    AppDetailResponseDTO getApplication(String appId, String username) throws GenericException;

    Optional<ApplicationEntity> findByAppId(String appId);

}
