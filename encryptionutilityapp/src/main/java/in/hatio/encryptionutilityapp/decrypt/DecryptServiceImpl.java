package in.hatio.encryptionutilityapp.decrypt;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.crypto.decryptDTO.DecryptRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.crypto.decryptDTO.DecryptResponseDTO;
import in.hatio.encryptionutilityapp.application.ApplicationEntity;
import in.hatio.encryptionutilityapp.application.ApplicationRepository;
import in.hatio.encryptionutilityapp.environment.EnvironmentEntity;
import in.hatio.encryptionutilityapp.environment.EnvironmentRepository;
import in.hatio.encryptionutilityapp.security.KeyConfig;
import org.springframework.stereotype.Service;

import static in.hatio.encryptionutilityapp.exception.GenericErrorCode.*;

@Service
public class DecryptServiceImpl implements DecryptService {

    private final DecryptEngine decryptEngine;
    private final KeyConfig keyConfig;
    private final ApplicationRepository applicationRepository;
    private final EnvironmentRepository environmentRepository;

    public DecryptServiceImpl(
            DecryptEngine decryptEngine, KeyConfig keyConfig, ApplicationRepository applicationRepository, EnvironmentRepository environmentRepository
    ) {
        this.decryptEngine = decryptEngine;
        this.keyConfig = keyConfig;
        this.applicationRepository = applicationRepository;
        this.environmentRepository = environmentRepository;
    }
    @Override
    public DecryptResponseDTO decrypt(DecryptRequestDTO decryptRequest, String username) throws GenericException {
        ApplicationEntity app =applicationRepository.findByAppId(decryptRequest.appId()).orElseThrow(()-> new GenericException(APPLICATION_ERROR));
        if(!app.getUser().getUsername().equals(username)){
            throw new GenericException(APPLICATION_ERROR);
        }
        EnvironmentEntity env= environmentRepository.findByEnvId(decryptRequest.envId()).orElseThrow(()-> new GenericException(ENVIRONMENT_ERROR));
        if(!env.getApplication().getUser().getUsername().equals(username)){
            throw new GenericException(ENVIRONMENT_ERROR);
        }

        String decryptedPayload = decryptEngine.verifyAndDecrypt(
                decryptRequest.encryptedData(),
                keyConfig.encryptionKey(), keyConfig.signingKey()
        );

        return new DecryptResponseDTO(
                decryptedPayload
        );
    }
}
