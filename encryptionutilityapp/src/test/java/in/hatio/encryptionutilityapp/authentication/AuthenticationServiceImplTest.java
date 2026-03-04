package in.hatio.encryptionutilityapp.authentication;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterResponseDTO;
import in.hatio.encryptionutilityapp.security.JwtUtil;
import in.hatio.encryptionutilityapp.user.UserEntity;
import in.hatio.encryptionutilityapp.user.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthenticationServiceImplTest {

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private UserService userService;

    @InjectMocks
    private AuthenticationServiceImpl authenticationService;

    @Test
    void loginTest() throws GenericException {

        String username = "User";
        String password="abc";
        String hash="hashed";


        UserEntity user = new UserEntity();
        user.setUsername(username);
        user.setPasswordHash(hash);

        when(passwordEncoder.matches("abc","hashed")).thenReturn(true);
        when(userService.findByUsername(username)).thenReturn(Optional.of(user));
        when(jwtUtil.generateToken(username)).thenReturn("mockedToken");

        LoginRequestDTO loginRequest= new LoginRequestDTO(username,password);
        LoginResponseDTO loginResponse= authenticationService.login(loginRequest);

        verify(jwtUtil,times(1)).generateToken(username);
        assertEquals("mockedToken", loginResponse.token());


    }

    @Test
    void registerTest() throws GenericException {
        String username="user";
        String email="email@mail.com";
        String password="password";

        RegisterRequestDTO registerRequest=new RegisterRequestDTO(username,email,password);
        RegisterResponseDTO registerResponse= authenticationService.register(registerRequest);

        verify(userService,times(1)).save(any(UserEntity.class));
        verify(passwordEncoder,times(1)).encode(password);
        assertNotNull(registerResponse);
    }

    @Test
    void existByEmail(){
        String username="user";
        String email="email@mail.com";
        String password="password";

        RegisterRequestDTO registerRequest=new RegisterRequestDTO(username,email,password);
        when(userService.existsByEmail(email)).thenReturn(true);

        assertThrows(GenericException.class,()->authenticationService.register(registerRequest));
        verify(userService,never()).save(any());

    }

    @Test
    void existByUsername(){
        String username="user";
        String email="email@mail.com";
        String password="password";

        RegisterRequestDTO registerRequest=new RegisterRequestDTO(username,email,password);
        when(userService.existsByUsername(username)).thenReturn(true);

        assertThrows(GenericException.class,()->authenticationService.register(registerRequest));
        verify(userService,never()).save(any());

    }

    @Test
    void passwordMismatch(){
        String username = "User";
        String password="abc";
        String hash="hashed";


        UserEntity user = new UserEntity();
        user.setUsername(username);
        user.setPasswordHash(hash);

        LoginRequestDTO loginRequest= new LoginRequestDTO(username,password);


        when(userService.findByUsername(username)).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(password,hash)).thenReturn(false);
        assertThrows(GenericException.class,()->authenticationService.login(loginRequest));
        verify(jwtUtil,never()).generateToken(username);
    }




}
