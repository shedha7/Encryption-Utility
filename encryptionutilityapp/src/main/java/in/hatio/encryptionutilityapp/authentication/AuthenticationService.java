package in.hatio.encryptionutilityapp.authentication;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterResponseDTO;

public interface AuthenticationService {
    LoginResponseDTO login(LoginRequestDTO login) throws GenericException;
    RegisterResponseDTO register(RegisterRequestDTO register) throws GenericException;
}
