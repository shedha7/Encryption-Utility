package in.hatio.encryptionutilityapp.decrypt;

import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create.AppCreateRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.crypto.decryptDTO.DecryptRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.crypto.encryptDTO.EncryptRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentRequestDTO;
import in.hatio.encryptionutilityapp.environment.EnvironmentRepository;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
@AutoConfigureMockMvc
public class DecryptionIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String token;
    private String appId;
    private String envId;
    private String encryptedData;

    @BeforeEach
    void init() throws Exception {
        RegisterRequestDTO registerRequest = new RegisterRequestDTO("user", "user@email", "password");
        String registerRequestJson = objectMapper.writeValueAsString(registerRequest);

        mockMvc.perform(post("/api/v1/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(registerRequestJson));

        LoginRequestDTO loginRequest = new LoginRequestDTO("user", "password");
        String loginJson = objectMapper.writeValueAsString(loginRequest);

        String loginResponse = mockMvc.perform(post("/api/v1/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        JsonNode jsonNode1 = objectMapper.readTree(loginResponse);
        token = jsonNode1.path("data").path("token").toString().replace("\"", "");

        AppCreateRequestDTO appCreateRequest = new AppCreateRequestDTO("app-name", "description", "scheme");
        String requestJson = objectMapper.writeValueAsString(appCreateRequest);

        String response = mockMvc.perform(post("/api/v1/application")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        JsonNode jsonNode2 = objectMapper.readTree(response);
        appId = jsonNode2.path("data").path("app_id").toString().replace("\"", "");


        EnvironmentRequestDTO environmentRequest = new EnvironmentRequestDTO("envName", appId);
        String envJson = objectMapper.writeValueAsString(environmentRequest);

        String response2 = mockMvc.perform(post("/api/v1/application/environments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(envJson)
                        .header("Authorization","Bearer "+token))
                .andReturn().getResponse().getContentAsString();
        JsonNode jsonNode3= objectMapper.readTree(response2);
        envId=jsonNode3.path("data").path("env_id").toString().replace("\"", "");

        EncryptRequestDTO encryptRequest = new EncryptRequestDTO(appId,envId,"PLAINTEXT");
        String encryptJson = objectMapper.writeValueAsString(encryptRequest);

        String response3=mockMvc.perform(post("/api/v1/encrypt")
                .content(encryptJson)
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + token))
                .andReturn().getResponse().getContentAsString();

        JsonNode jsonNode4= objectMapper.readTree(response3);
        encryptedData=jsonNode4.path("data").path("encrypted_data").toString().replace("\"", "");
    }

    @Test
    void shouldDecryptPayloadSuccessfully() throws Exception {
        DecryptRequestDTO decryptRequest = new DecryptRequestDTO(appId,envId,encryptedData);
        String decryptJson = objectMapper.writeValueAsString(decryptRequest);

        mockMvc.perform(post("/api/v1/decrypt")
                .contentType(MediaType.APPLICATION_JSON)
                .content(decryptJson)
                .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());

    }
    @Test
    void shouldFailWhenApplicationDoesNotExist() throws Exception {

        EncryptRequestDTO encryptRequest =
                new EncryptRequestDTO("INVALID_APP", envId, "PLAINTEXT");

        mockMvc.perform(post("/api/v1/encrypt")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(encryptRequest))
                        .header("Authorization","Bearer " + token))
                .andExpect(status().isBadRequest());
    }
    @Test
    void shouldFailWhenEnvironmentDoesNotExist() throws Exception {

        EncryptRequestDTO encryptRequest =
                new EncryptRequestDTO(appId, "INVALID_ENV", "PLAINTEXT");

        mockMvc.perform(post("/api/v1/encrypt")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(encryptRequest))
                        .header("Authorization","Bearer " + token))
                .andExpect(status().isBadRequest());
    }

}
