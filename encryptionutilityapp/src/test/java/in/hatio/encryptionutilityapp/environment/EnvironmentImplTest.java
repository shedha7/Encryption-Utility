package in.hatio.encryptionutilityapp.environment;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentResponseDTO;
import in.hatio.encryptionutilityapp.application.ApplicationEntity;
import in.hatio.encryptionutilityapp.application.ApplicationRepository;
import in.hatio.encryptionutilityapp.user.UserEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EnvironmentImplTest {

    @Mock
    private ApplicationRepository applicationRepository;

    @Mock
    private EnvironmentRepository environmentRepository;

    @InjectMocks
    EnvironmentServiceImpl environmentService;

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
    void createEnvironmentTest() throws GenericException {
        String appId="APP1";
        String username="user";
        String envName="env";

        user.setUsername(username);

        app.setAppId(appId);
        app.setUser(user);

        when(applicationRepository.findByAppId(appId)).thenReturn(Optional.of(app));
        EnvironmentRequestDTO environmentRequest=new EnvironmentRequestDTO(envName,appId);

        EnvironmentResponseDTO environmentResponse= environmentService.createEnvironment(environmentRequest,username);

        assertEquals("env",environmentResponse.envName());
        assertNotNull(environmentResponse.envId());
        verify(environmentRepository,times(1)).save(any(EnvironmentEntity.class));
    }

    @Test
    void getEnvironment() throws GenericException {
        String envName="env";
        String envId="ENV1";
        String username="user";

        env.setEnvName(envName);
        env.setEnvId(envId);

        when(environmentRepository.findByEnvId(envId)).thenReturn(Optional.of(env));
        EnvironmentResponseDTO environmentResponse=environmentService.getEnvironment(envId,username);

        assertEquals(envId,environmentResponse.envId());
        assertEquals(envName,environmentResponse.envName());
    }

    @Test
    void usernameMismatch(){
        String appId="APP1";
        String username="user";

        user.setUsername(username);

        ApplicationEntity app = new ApplicationEntity();
        app.setAppId(appId);
        app.setUser(user);
        EnvironmentRequestDTO environmentRequest=new EnvironmentRequestDTO("envName",appId);

        when(applicationRepository.findByAppId(appId)).thenReturn(Optional.of(app));
        assertThrows(GenericException.class,()->environmentService.createEnvironment(environmentRequest,"wrong_username"));

    }

    @Test
    void findByApplicationTest(){


        app.setAppName("App1");

        EnvironmentEntity env1= new EnvironmentEntity();
        env1.setEnvName("env1");

        EnvironmentEntity env2= new EnvironmentEntity();
        env2.setEnvName("env2");

        List<EnvironmentEntity> envList = List.of(env1,env2);

        when(environmentRepository.findByApplication(app)).thenReturn(envList);

        List<EnvironmentEntity> response = environmentService.findByApplication(app);
        assertEquals(2,response.size());
        assertEquals(env1.getEnvName(),response.get(0).getEnvName());

    }

    @Test
    void shouldThrowExceptionWhenAppNameExist(){
        EnvironmentRequestDTO createRequest= new EnvironmentRequestDTO("env-name","app-id");
        when(environmentRepository.existsByEnvName("env-name")).thenReturn(true);
        assertThrows(GenericException.class,()->environmentService.createEnvironment(createRequest,"username"));
        verify(environmentRepository,never()).save(any());
    }
}
