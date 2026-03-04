package in.hatio.encryptionutilityapp.authentication;

import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterRequestDTO;
import in.hatio.encryptionutilityapp.user.UserRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Transactional
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class AuthenticationIntegrationTest {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void shouldRegisterUserSuccessfully() throws Exception {
        RegisterRequestDTO registerRequest = new RegisterRequestDTO("user","user@email","password");
        String requestJson = objectMapper.writeValueAsString(registerRequest);

        mockMvc.perform(post("/api/v1/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isOk());

        assert userRepository.findByUsername("user").isPresent();
    }

    @Test
    void shouldFailWhenUsernameAlreadyExist() throws Exception {
        RegisterRequestDTO request1 = new RegisterRequestDTO("user","user1@email","password");
        RegisterRequestDTO request2 = new RegisterRequestDTO("user","user2@email","password");

        String requestJson1 = objectMapper.writeValueAsString(request1);
        String requestJson2 = objectMapper.writeValueAsString(request2);


        mockMvc.perform(post("/api/v1/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson1));

        mockMvc.perform(post("/api/v1/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson2))
                .andExpect(status().is4xxClientError());

    }
    @Test
    void shouldFailWhenEmailAlreadyExist() throws Exception {
        RegisterRequestDTO request1 = new RegisterRequestDTO("user1","user@email","password");
        RegisterRequestDTO request2 = new RegisterRequestDTO("user2","user@email","password");

        String requestJson1 = objectMapper.writeValueAsString(request1);
        String requestJson2 = objectMapper.writeValueAsString(request2);


        mockMvc.perform(post("/api/v1/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson1));

        mockMvc.perform(post("/api/v1/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson2))
                .andExpect(status().is4xxClientError());

    }

    @Test
    void shouldLoginUserSuccessfully() throws Exception {
        RegisterRequestDTO registerRequest = new RegisterRequestDTO("user","user@email","password");
        String requestJson = objectMapper.writeValueAsString(registerRequest);

        mockMvc.perform(post("/api/v1/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson));

        LoginRequestDTO loginRequest = new LoginRequestDTO("user","password");
        String loginJson=objectMapper.writeValueAsString(loginRequest);

        mockMvc.perform(post("/api/v1/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginJson))
                .andExpect(status().isOk());
    }

    @Test
    void shouldFailLoginWhenPasswordMismatches() throws Exception {
        RegisterRequestDTO registerRequest = new RegisterRequestDTO("user","user@email","password");
        String requestJson= objectMapper.writeValueAsString(registerRequest);

        mockMvc.perform(post("/api/v1/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson));

        LoginRequestDTO loginRequest = new LoginRequestDTO("user","wrong-password");
        String loginJson=objectMapper.writeValueAsString(loginRequest);

        mockMvc.perform(post("/api/v1/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson))
                        .andExpect(status().is4xxClientError());

    }

    @Test
    void shouldReturnTokenAfterLogin() throws Exception{
        RegisterRequestDTO registerRequest = new RegisterRequestDTO("user","user@email","password");
        String requestJson = objectMapper.writeValueAsString(registerRequest);

        mockMvc.perform(post("/api/v1/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson));

        LoginRequestDTO loginRequest = new LoginRequestDTO("user","password");
        String loginJson=objectMapper.writeValueAsString(loginRequest);

        mockMvc.perform(post("/api/v1/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson))
                        .andExpect(status().isOk())
                        .andExpect(jsonPath("$.data.token").exists());

    }
}
