package in.hatio.encryptionutilityapp.encrypt;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.crypto.encryptDTO.EncryptRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.crypto.encryptDTO.EncryptResponseDTO;
import in.hatio.encryptionutilityapp.application.ApplicationEntity;
import in.hatio.encryptionutilityapp.application.ApplicationRepository;
import in.hatio.encryptionutilityapp.environment.EnvironmentEntity;
import in.hatio.encryptionutilityapp.environment.EnvironmentRepository;
import in.hatio.encryptionutilityapp.security.KeyConfig;
import org.springframework.stereotype.Service;

import static in.hatio.encryptionutilityapp.exception.GenericErrorCode.*;

@Service
public class EncryptServiceImpl implements EncryptService{
    private final EncryptEngine encryptEngine;
    private final KeyConfig keyConfig;
    private final ApplicationRepository applicationRepository;
    private final EnvironmentRepository environmentRepository;

    public EncryptServiceImpl(EncryptEngine encryptEngine, KeyConfig keyConfig, ApplicationRepository applicationRepository, EnvironmentRepository environmentRepository) {
        this.encryptEngine = encryptEngine;
        this.keyConfig = keyConfig;
        this.applicationRepository = applicationRepository;
        this.environmentRepository = environmentRepository;
    }

    @Override
    public EncryptResponseDTO encrypt(EncryptRequestDTO encryptRequest, String username) throws GenericException {
        ApplicationEntity app =applicationRepository.findByAppId(encryptRequest.appId()).orElseThrow(()-> new GenericException(APPLICATION_ERROR));
        if(!app.getUser().getUsername().equals(username)){
            throw new GenericException(APPLICATION_ERROR);
        }
        EnvironmentEntity env= environmentRepository.findByEnvId(encryptRequest.envId()).orElseThrow(()-> new GenericException(ENVIRONMENT_ERROR));
        if(!env.getApplication().getUser().getUsername().equals(username)){
            throw new GenericException(ENVIRONMENT_ERROR);
        }

        String encryptedPayload = encryptEngine.encryptAndSign(encryptRequest.payload(),keyConfig.encryptionKey(), keyConfig.signingKey());

        return new EncryptResponseDTO(
                encryptedPayload
        );

    }


}
