package in.hatio.encryptionutilityapp.encrypt;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.crypto.encryptDTO.EncryptRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.crypto.encryptDTO.EncryptResponseDTO;
import in.hatio.encryptionutilityapp.application.ApplicationEntity;
import in.hatio.encryptionutilityapp.application.ApplicationRepository;
import in.hatio.encryptionutilityapp.environment.EnvironmentEntity;
import in.hatio.encryptionutilityapp.environment.EnvironmentRepository;
import in.hatio.encryptionutilityapp.security.KeyConfig;
import in.hatio.encryptionutilityapp.user.UserEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EncryptServiceImplTest {
    @Mock
    private EncryptEngine encryptEngine;
    @Mock
    private KeyConfig keyConfig;
    @Mock
    private ApplicationRepository applicationRepository;
    @Mock
    private EnvironmentRepository environmentRepository;
    @InjectMocks
    EncryptServiceImpl encryptService;

    private UserEntity user;
    private ApplicationEntity app;
    private EnvironmentEntity env;

    @BeforeEach
    void init(){
        user = new UserEntity();
        app = new ApplicationEntity();
        env = new EnvironmentEntity();
    }

    @Test
    void shouldReturnEncryptedText() throws GenericException {
        String appName = "AppName";
        String appId = "APP1";
        String envId = "ENV1";
        String payload = "payload";
        String encryptionKey = "enc-key";
        String signingKey = "sign-key";
        String encryptedText = "hdsnkddj";
        String username = "username";

        user.setUsername(username);

        app.setAppName(appName);
        app.setAppId(appId);
        app.setUser(user);

        env.setEnvId(envId);
        env.setApplication(app);

        EncryptRequestDTO encryptRequest = new EncryptRequestDTO(appId, envId, payload);
        when(applicationRepository.findByAppId(appId)).thenReturn(Optional.of(app));
        when(environmentRepository.findByEnvId(envId)).thenReturn(Optional.of(env));
        when(keyConfig.encryptionKey()).thenReturn(encryptionKey);
        when(keyConfig.signingKey()).thenReturn(signingKey);
        when(encryptEngine.encryptAndSign(payload, encryptionKey, signingKey)).thenReturn(encryptedText);
        EncryptResponseDTO response = encryptService.encrypt(encryptRequest, username);

        assertEquals(encryptedText, response.encryptedData());

    }

    @Test
    void shouldThrowExceptionWhenUsernameMismatchFromApplication() {
        String appName = "AppName";
        String appId = "APP1";
        String envId = "ENV1";
        String username = "username";
        String payload = "payload";

        user.setUsername(username);

        app.setAppName(appName);
        app.setAppId(appId);
        app.setUser(user);


        EncryptRequestDTO encryptRequest = new EncryptRequestDTO(appId, envId, payload);
        when(applicationRepository.findByAppId(appId)).thenReturn(Optional.of(app));

        assertThrows(GenericException.class, () -> encryptService.encrypt(encryptRequest, "wrong-username"));
    }
    @Test
    void shouldThrowExceptionWhenUsernameMismatchFromEnvironment() {
        String appId = "appId2";
        String envId = "ENV1";
        String payload = "payload";

        user.setUsername("username");

        app.setAppName("appName1");
        app.setAppId("APP1");
        app.setUser(user);

        env.setEnvId(envId);
        env.setApplication(app);

        UserEntity user2 = new UserEntity();
        user2.setUsername("wrong-username");

        ApplicationEntity app1 = new ApplicationEntity();
        app1.setAppName("appName2");
        app1.setAppId("appId2");
        app1.setUser(user2);


        EncryptRequestDTO encryptRequest = new EncryptRequestDTO(appId, envId, payload);
        when(applicationRepository.findByAppId(appId)).thenReturn(Optional.of(app1));
        when(environmentRepository.findByEnvId(envId)).thenReturn(Optional.of(env));

        assertThrows(GenericException.class, () -> encryptService.encrypt(encryptRequest, "wrong-username"));
    }

}




