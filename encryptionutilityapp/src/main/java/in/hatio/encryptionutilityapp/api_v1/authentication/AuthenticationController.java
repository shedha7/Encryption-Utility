package in.hatio.encryptionutilityapp.api_v1.authentication;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.common.BaseController;
import in.hatio.encryptionutilityapp.api_v1.common.GenericSuccessResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.common.SuccessMessage;
import in.hatio.encryptionutilityapp.authentication.AuthenticationService;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.login.LoginResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.authentication.authenticationDTO.register.RegisterResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.Route;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(Route.V1_NAMESPACE)
public class AuthenticationController extends BaseController {
    private final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping(Route.LOGIN)
    public ResponseEntity<GenericSuccessResponseDTO<LoginResponseDTO>>login(
            @Valid @RequestBody LoginRequestDTO login) throws GenericException {
        return createSuccessResponse(SuccessMessage.USER_LOGIN,authenticationService.login(login));
    }

    @PostMapping(Route.REGISTER)
    public ResponseEntity<GenericSuccessResponseDTO<RegisterResponseDTO>> register(
            @Valid @RequestBody RegisterRequestDTO register) throws GenericException {
        return createSuccessResponse(SuccessMessage.USER_REGISTER,authenticationService.register(register));
    }

}
