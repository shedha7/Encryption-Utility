package in.hatio.encryptionutilityapp.authentication;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterResponseDTO;
import in.hatio.encryptionutilityapp.user.UserEntity;
import in.hatio.encryptionutilityapp.security.JwtUtil;
import in.hatio.encryptionutilityapp.user.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static in.hatio.encryptionutilityapp.exception.GenericErrorCode.*;

@Service
public class AuthenticationServiceImpl implements AuthenticationService{
     private final PasswordEncoder passwordEncoder;
     private final JwtUtil jwtUtil;
     private final UserService userService;


    public AuthenticationServiceImpl(PasswordEncoder passwordEncoder, JwtUtil jwtUtil, UserService userService) {
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }


    @Override
    public LoginResponseDTO login(LoginRequestDTO login) throws GenericException {

        UserEntity user = userService.findByUsername(login.username()).orElseThrow(() -> new GenericException(AUTHENTICATION_ERROR));

        if(!passwordEncoder.matches(login.password(), user.getPasswordHash())) {
            throw new GenericException(AUTHENTICATION_ERROR);
        }

        String token = jwtUtil.generateToken(user.getUsername());

        return new LoginResponseDTO(
                token
        );
    }

    @Override
    public RegisterResponseDTO register(RegisterRequestDTO RegisterRequest) throws GenericException {

        if(userService.existsByEmail(RegisterRequest.email())){
            throw new GenericException(EMAIL_REDUNDANCY);
        }
        if (userService.existsByUsername(RegisterRequest.username())) {
            throw new GenericException(USERNAME_REDUNDANCY);
        }

        UserEntity user = new UserEntity();
        user.setId(UUID.randomUUID().toString());
        user.setUserId(generateUserId());
        user.setUsername(RegisterRequest.username());
        user.setEmail(RegisterRequest.email());
        user.setPasswordHash(passwordEncoder.encode(RegisterRequest.password()));
        userService.save(user);


        return new RegisterResponseDTO(
        );
    }

    private String generateUserId() {
        return "USER"+ System.currentTimeMillis();
    }
}
