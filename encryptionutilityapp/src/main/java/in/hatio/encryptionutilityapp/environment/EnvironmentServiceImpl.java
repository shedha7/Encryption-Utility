package in.hatio.encryptionutilityapp.environment;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentResponseDTO;
import in.hatio.encryptionutilityapp.application.ApplicationEntity;
import in.hatio.encryptionutilityapp.application.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static in.hatio.encryptionutilityapp.exception.GenericErrorCode.*;

@Service
public class EnvironmentServiceImpl implements EnvironmentService {

    private final ApplicationRepository applicationRepository;
    private final EnvironmentRepository environmentRepository;

    public EnvironmentServiceImpl(ApplicationRepository applicationRepository, EnvironmentRepository environmentRepository) {
        this.applicationRepository = applicationRepository;
        this.environmentRepository = environmentRepository;
    }

    @Override
    public EnvironmentResponseDTO createEnvironment(EnvironmentRequestDTO environmentRequest, String username) throws GenericException {

        if(environmentRepository.existsByEnvName(environmentRequest.envName())){throw new GenericException(ENVIRONMENT_EXISTS);}


        ApplicationEntity app = applicationRepository.findByAppId(environmentRequest.appId())
                .orElseThrow(() -> new GenericException(APPLICATION_ERROR));
        if(!app.getUser().getUsername().equals(username)){
            throw new GenericException(AUTHENTICATION_ERROR);
        }

            EnvironmentEntity env = new EnvironmentEntity();
            env.setId(UUID.randomUUID().toString());
            env.setEnvId(generateEnvId());
            env.setApplication(app);
            env.setEnvName(environmentRequest.envName());
            environmentRepository.save(env);


            return new EnvironmentResponseDTO(
                    env.getEnvId(),
                    env.getEnvName()
            );
        }


    @Override
    public List<EnvironmentEntity> findByApplication(ApplicationEntity application) {
        return environmentRepository.findByApplication(application);
    }

    @Override
    public EnvironmentResponseDTO getEnvironment(String envId, String username) throws GenericException {
        EnvironmentEntity env= environmentRepository.findByEnvId(envId).orElseThrow(()-> new GenericException(ENVIRONMENT_ERROR));
        return new EnvironmentResponseDTO(
                env.getEnvId(),
                env.getEnvName()
        );
    }

    private String generateEnvId() {
        return "ENV" + System.currentTimeMillis();
    }

}
