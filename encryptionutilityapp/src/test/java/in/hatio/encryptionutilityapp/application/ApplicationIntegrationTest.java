package in.hatio.encryptionutilityapp.application;

import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create.AppCreateRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterRequestDTO;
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
public class ApplicationIntegrationTest {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private MockMvc mockMvc;

    private String token;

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

    }

    @Test
    void shouldCreateApplicationSuccessfully() throws Exception {

        AppCreateRequestDTO appCreateRequest = new AppCreateRequestDTO("app-name","description","scheme");
        String requestJson = objectMapper.writeValueAsString(appCreateRequest);

        mockMvc.perform(post("/api/v1/application")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson)
                        .header("Authorization" ,"Bearer " + token))
                        .andExpect(status().isOk());

        assert applicationRepository.existsByAppName("app-name");
    }

    @Test
    void shouldFailWhenAppNameExists() throws Exception {
        AppCreateRequestDTO appCreateRequest = new AppCreateRequestDTO("app-name","description","scheme");
        String requestJson = objectMapper.writeValueAsString(appCreateRequest);

        mockMvc.perform(post("/api/v1/application")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson)
                .header("Authorization" ,"Bearer " + token));

        mockMvc.perform(post("/api/v1/application")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson)
                .header("Authorization" ,"Bearer " + token))
                .andExpect(status().is4xxClientError());

    }

    @Test
    void shouldFailWhenUsernameMismatches() throws Exception {
        AppCreateRequestDTO appCreateRequest = new AppCreateRequestDTO("app-name","description","scheme");
        String requestJson = objectMapper.writeValueAsString(appCreateRequest);

        mockMvc.perform(post("/api/v1/application")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson)
                .header("Authorization" ,"Bearer " + "wrong-token"))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldListAllTheApplications() throws Exception {
        mockMvc.perform(get("/api/v1/application")
                .header("Authorization" ,"Bearer " + token))
                .andExpect(status().isOk());

    }

    @Test
    void shouldListDetailsOfApplication() throws Exception {
        AppCreateRequestDTO appCreateRequest = new AppCreateRequestDTO("app-name","description","scheme");
        String requestJson = objectMapper.writeValueAsString(appCreateRequest);

        String response=mockMvc.perform(post("/api/v1/application")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson)
                        .header("Authorization" ,"Bearer " + token))
                        .andExpect(status().isOk())
                        .andReturn().getResponse().getContentAsString();

        JsonNode jsonNode = objectMapper.readTree(response);
        String appId = jsonNode.path("data").path("app_id").toString().replace("\"", "");

        mockMvc.perform(get("/api/v1/application/{appId}",appId)
                .header("Authorization" ,"Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void shouldFailWhenAppDoesNotExist() throws Exception {
        AppCreateRequestDTO appCreateRequest = new AppCreateRequestDTO("app-name","description","scheme");
        String requestJson = objectMapper.writeValueAsString(appCreateRequest);

        mockMvc.perform(post("/api/v1/application")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson)
                        .header("Authorization" ,"Bearer " + token))
                        .andExpect(status().isOk());


        mockMvc.perform(get("/api/v1/application/{appId}","wrong-appId")
                        .header("Authorization" ,"Bearer " + token))
                .andExpect(status().is4xxClientError());
    }

}
