package in.hatio.encryptionutilityapp.application;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create.AppCreateRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create.AppCreateResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.detail.AppDetailResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.list.AppListDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.list.AppListResponseDTO;
import in.hatio.encryptionutilityapp.environment.EnvironmentService;
import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentResponseDTO;
import in.hatio.encryptionutilityapp.environment.EnvironmentEntity;
import in.hatio.encryptionutilityapp.user.UserEntity;
import in.hatio.encryptionutilityapp.environment.EnvironmentRepository;
import in.hatio.encryptionutilityapp.user.UserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static in.hatio.encryptionutilityapp.exception.GenericErrorCode.*;

@Service
public class ApplicationServiceImpl implements ApplicationService{
    private final UserService userService;
    private final ApplicationRepository applicationRepository;
    private final EnvironmentService environmentService;

    public ApplicationServiceImpl(UserService userService, ApplicationRepository applicationRepository, EnvironmentRepository environmentRepository, EnvironmentService environmentService) {
        this.userService = userService;
        this.applicationRepository = applicationRepository;
        this.environmentService = environmentService;
    }


    @Override
    public AppCreateResponseDTO createApplication(AppCreateRequestDTO appCreateRequest, String username) throws GenericException {

        UserEntity user = userService.findByUsername(username)
                .orElseThrow(() -> new GenericException(AUTHENTICATION_ERROR));

        if(applicationRepository.existsByAppName(appCreateRequest.appName())){throw new GenericException(APPLICATION_EXISTS);}

        ApplicationEntity application= new ApplicationEntity();

        application.setId(UUID.randomUUID().toString());
        application.setAppId(generateAppId());
        application.setAppName(appCreateRequest.appName());
        application.setDescription(appCreateRequest.description());
        application.setScheme(appCreateRequest.scheme());
        application.setUser(user);

        applicationRepository.save(application);
        return new AppCreateResponseDTO(
                application.getAppId());
    }

    private String generateAppId() {
        return "APP" + System.currentTimeMillis();
    }

    @Override
    public AppListResponseDTO getAllApplications(String username) throws GenericException {
        UserEntity user = userService.findByUsername(username)
                .orElseThrow(() -> new GenericException(AUTHENTICATION_ERROR));
        String userId = user.getId();
        List<ApplicationEntity> applications= applicationRepository.findByUserId(userId);

        List<AppListDTO> appList = new ArrayList<>();

        for(ApplicationEntity app:applications){
            appList.add(
                    new AppListDTO(
                            app.getAppId(),
                            app.getAppName()
                    )
            );
        }
        return new AppListResponseDTO(
                appList
        );
    }

    @Override
    public AppDetailResponseDTO getApplication(String appId, String username) throws GenericException {

        ApplicationEntity application = applicationRepository.findByAppId(appId)
                .orElseThrow(() -> new GenericException(APPLICATION_ERROR));
        if(! application.getUser().getUsername().equals(username)){
            throw new GenericException(AUTHENTICATION_ERROR);
        }

        List<EnvironmentEntity> environments =
                environmentService.findByApplication(application);
        List<EnvironmentResponseDTO> envList= new ArrayList<>();


        for(EnvironmentEntity env: environments.stream().toList()){
            envList.add(
                    new EnvironmentResponseDTO(
                            env.getEnvId(),
                            env.getEnvName()
                    )
            );
        }

        return new AppDetailResponseDTO(
                        application.getAppId(),
                        application.getAppName(),
                        application.getDescription(),
                        application.getScheme(),
                        envList


        );

    }

    @Override
    public Optional<ApplicationEntity> findByAppId(String appId) {
        return applicationRepository.findByAppId(appId);
    }
}
