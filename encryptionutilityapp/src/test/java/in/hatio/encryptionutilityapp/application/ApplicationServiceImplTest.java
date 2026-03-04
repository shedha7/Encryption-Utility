package in.hatio.encryptionutilityapp.application;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create.AppCreateRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create.AppCreateResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.detail.AppDetailResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.list.AppListResponseDTO;
import in.hatio.encryptionutilityapp.environment.EnvironmentEntity;
import in.hatio.encryptionutilityapp.environment.EnvironmentService;
import in.hatio.encryptionutilityapp.user.UserEntity;
import in.hatio.encryptionutilityapp.user.UserService;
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
public class ApplicationServiceImplTest {
    @Mock
    private  UserService userService;

    @Mock
    private  ApplicationRepository applicationRepository;

    @Mock
    private  EnvironmentService environmentService;

    @InjectMocks
    private ApplicationServiceImpl applicationService;

    private UserEntity user;
    private ApplicationEntity app;


    @BeforeEach
    void init(){
        user = new UserEntity();
        app = new ApplicationEntity();
    }

    @Test
    void testCreateApplication() throws GenericException {

        String username ="User";

        user.setId("1");
        user.setUsername(username);

        when(userService.findByUsername(username)).thenReturn(Optional.of(user));
        AppCreateRequestDTO createRequest= new AppCreateRequestDTO("App1", "encryption application","JOSE");
        AppCreateResponseDTO createResponse = applicationService.createApplication(createRequest,username);
        assertNotNull(createResponse.appId());
        verify(applicationRepository, times(1)).save(any(ApplicationEntity.class));
    }


    @Test
    void testGetAllApplication() throws GenericException {
        String username ="User";

        user.setId("1");
        user.setUsername(username);

        ApplicationEntity app1 = new ApplicationEntity();
        app1.setAppId("APP1");
        app1.setAppName("App One");

        ApplicationEntity app2 = new ApplicationEntity();
        app2.setAppId("APP2");
        app2.setAppName("App Two");

        when(userService.findByUsername(username)).thenReturn(Optional.of(user));
        when(applicationRepository.findByUserId("1")).thenReturn(List.of(app1,app2));
        AppListResponseDTO appListResponse= applicationService.getAllApplications(username);

        assertEquals(2,appListResponse.applications().size());
        assertEquals("APP1", appListResponse.applications().get(0).appId());
        assertEquals("App One", appListResponse.applications().get(0).appName());
    }

    @Test
    void testGetApplication() throws GenericException {

        String username="User1";

        user.setUsername(username);

        String appId= "1";
        ApplicationEntity application=new ApplicationEntity();
        application.setAppId(appId);
        application.setAppName("APP1");
        application.setDescription("Encryption Application");
        application.setScheme("JOSE");
        application.setUser(user);

        EnvironmentEntity env1= new EnvironmentEntity();
        env1.setEnvName("envOne");
        env1.setEnvId("ENV1");

        EnvironmentEntity env2= new EnvironmentEntity();
        env2.setEnvName("envTwo");
        env2.setEnvId("ENV2");

        when(applicationRepository.findByAppId(appId)).thenReturn(Optional.of(application));
        when(environmentService.findByApplication(application)).thenReturn(List.of(env1,env2));

        AppDetailResponseDTO appDetailResponse=applicationService.getApplication(appId,username);

        assertEquals("1", appDetailResponse.appId());
        assertEquals("APP1", appDetailResponse.appName());
        assertEquals("Encryption Application", appDetailResponse.description());
        assertEquals("JOSE", appDetailResponse.scheme());
        assertEquals(2, appDetailResponse.environments().size());
        assertEquals("ENV1", appDetailResponse.environments().get(0).envId());
        assertEquals("envOne", appDetailResponse.environments().get(0).envName());
    }

    @Test
    void findByAppIdTest(){
        String appId ="APP1";
        app.setAppId(appId);

        when(applicationRepository.findByAppId(appId))
                .thenReturn(Optional.of(app));
        Optional<ApplicationEntity> result= applicationService.findByAppId(appId);
        assertNotNull(result);
    }

    @Test
    void usernameMismatchTest(){
        String appId ="APP1";
        String username="user";

        user.setUsername(username);

        app.setAppId(appId);
        app.setUser(user);

        when(applicationRepository.findByAppId(appId)).thenReturn(Optional.of(app));
        assertThrows(GenericException.class,
                () -> applicationService.getApplication(appId,"wrong_username"));
    }

    @Test
    void shouldThrowExceptionWhenAppNameExist(){

        user.setUsername("username");

        when(userService.findByUsername("username")).thenReturn(Optional.of(user));
        AppCreateRequestDTO createRequest= new AppCreateRequestDTO("app_name","description","scheme");
        when(applicationRepository.existsByAppName("app_name")).thenReturn(true);
        assertThrows(GenericException.class,()->applicationService.createApplication(createRequest,"username"));
        verify(applicationRepository,never()).save(any());
    }
}
