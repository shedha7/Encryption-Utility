package in.hatio.encryptionutilityapp.environment;

import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create.AppCreateRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentRequestDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
@AutoConfigureMockMvc
public class EnvironmentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private EnvironmentRepository environmentRepository;

    private String token;
    private String appId;
    private String envJson;


    @BeforeEach
    void init() throws Exception {
        RegisterRequestDTO registerRequest = new RegisterRequestDTO("user","user@email","password");
        String registerRequestJson = objectMapper.writeValueAsString(registerRequest);

        mockMvc.perform(post("/api/v1/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(registerRequestJson));

        LoginRequestDTO loginRequest = new LoginRequestDTO("user","password");
        String loginJson=objectMapper.writeValueAsString(loginRequest);

        String loginResponse= mockMvc.perform(post("/api/v1/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        JsonNode jsonNode = objectMapper.readTree(loginResponse);
        token = jsonNode.path("data").path("token").toString().replace("\"", "");

        AppCreateRequestDTO appCreateRequest = new AppCreateRequestDTO("app-name","description","scheme");
        String requestJson = objectMapper.writeValueAsString(appCreateRequest);

        String response=mockMvc.perform(post("/api/v1/application")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson)
                        .header("Authorization" ,"Bearer " + token))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        JsonNode json = objectMapper.readTree(response);
        appId = json.path("data").path("app_id").toString().replace("\"", "");


        EnvironmentRequestDTO environmentRequest = new EnvironmentRequestDTO("envName",appId);
        envJson= objectMapper.writeValueAsString(environmentRequest);

    }

    @Test
    void shouldCreateEnvironment() throws Exception {
        mockMvc.perform(post("/api/v1/application/environments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(envJson)
                .header("Authorization","Bearer "+token))
                .andExpect(status().isOk());

        assert environmentRepository.existsByEnvName("envName");

    }

    @Test
    void shouldFailWhenEnvironmentNameAlreadyExists() throws Exception{
        mockMvc.perform(post("/api/v1/application/environments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(envJson)
                .header("Authorization","Bearer "+token));

        EnvironmentRequestDTO environmentRequest2 = new EnvironmentRequestDTO("envName",appId);
        String envJson2= objectMapper.writeValueAsString(environmentRequest2);

        mockMvc.perform(post("/api/v1/application/environments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(envJson2)
                        .header("Authorization","Bearer "+token))
                .andExpect(status().is4xxClientError());

    }

    @Test
    void shouldListAllEnvironments() throws Exception {
        String response = mockMvc.perform(post("/api/v1/application/environments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(envJson)
                .header("Authorization","Bearer "+token))
                        .andReturn().getResponse().getContentAsString();
        JsonNode jsonNode= objectMapper.readTree(response);
        String envId=jsonNode.path("data").path("env_id").toString().replace("\"", "");

        mockMvc.perform((get("/api/v1/application/environments/{evdId}",envId)).header("Authorization","Bearer "+token)).andExpect(status().isOk());
    }

}
