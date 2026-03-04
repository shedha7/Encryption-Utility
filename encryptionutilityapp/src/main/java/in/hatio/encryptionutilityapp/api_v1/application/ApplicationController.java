package in.hatio.encryptionutilityapp.api_v1.application;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.common.BaseController;
import in.hatio.encryptionutilityapp.api_v1.common.GenericSuccessResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.common.SuccessMessage;
import in.hatio.encryptionutilityapp.application.ApplicationService;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create.AppCreateRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.create.AppCreateResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.detail.AppDetailResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.application.applicationDTO.list.AppListResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.Route;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Route.V1_NAMESPACE)
public class ApplicationController extends BaseController {
    private final ApplicationService applicationService;


    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping(Route.APPLICATION)
    public ResponseEntity<GenericSuccessResponseDTO<AppCreateResponseDTO>> createApplications(
            @Valid
            @RequestBody
            AppCreateRequestDTO createRequestDTO)throws GenericException {
        String username= getAuthenticatedUsername();
        return createSuccessResponse(SuccessMessage.APPLICATION_CREATED,applicationService.createApplication(createRequestDTO,username));
    }

    @GetMapping(Route.APPLICATION)
    public ResponseEntity<GenericSuccessResponseDTO<AppListResponseDTO>> getAllApplications()throws GenericException{
        String username= getAuthenticatedUsername();
        return createSuccessResponse(SuccessMessage.APPLICATION_FETCHED,applicationService.getAllApplications(username));
    }

    @GetMapping(Route.APPLICATION_ID)
    public ResponseEntity<GenericSuccessResponseDTO<AppDetailResponseDTO>> getApplication(@PathVariable("appId") String appId)throws GenericException{
        String username= getAuthenticatedUsername();
        return createSuccessResponse(SuccessMessage.APPLICATION_DETAILS,applicationService.getApplication(appId,username));
    }


}
