package in.hatio.encryptionutilityapp.api_v1.environment;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.common.BaseController;
import in.hatio.encryptionutilityapp.api_v1.common.GenericSuccessResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.common.SuccessMessage;
import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentRequestDTO;
import in.hatio.encryptionutilityapp.environment.EnvironmentService;
import in.hatio.encryptionutilityapp.api_v1.environment.environmentDTO.EnvironmentResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.Route;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Route.V1_NAMESPACE)

public class EnvironmentController extends BaseController {

    private final EnvironmentService environmentService;

    public EnvironmentController(EnvironmentService environmentService) {
        this.environmentService = environmentService;
    }

    @PostMapping(Route.ENVIRONMENT)
    public ResponseEntity<GenericSuccessResponseDTO<EnvironmentResponseDTO>> createEnvironment(
            @Valid
            @RequestBody EnvironmentRequestDTO environmentRequest
    )throws GenericException
    {
        String username= getAuthenticatedUsername();
        return createSuccessResponse(SuccessMessage.ENVIRONMENT_CREATE,environmentService.createEnvironment(environmentRequest,username));
    }
    @GetMapping(Route.ENVIRONMENT_ID)
    public ResponseEntity<GenericSuccessResponseDTO<EnvironmentResponseDTO>> getEnvironment(
            @Valid
            @PathVariable("envId") String envId) throws GenericException {
        String username= getAuthenticatedUsername();
        return createSuccessResponse(SuccessMessage.ENVIRONMENT_FETCH, environmentService.getEnvironment(envId,username));
    }

}
