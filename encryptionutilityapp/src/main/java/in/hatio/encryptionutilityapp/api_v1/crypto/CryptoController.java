package in.hatio.encryptionutilityapp.api_v1.crypto;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.Route;
import in.hatio.encryptionutilityapp.api_v1.common.BaseController;
import in.hatio.encryptionutilityapp.api_v1.common.GenericSuccessResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.common.SuccessMessage;
import in.hatio.encryptionutilityapp.api_v1.crypto.decryptDTO.DecryptRequestDTO;
import in.hatio.encryptionutilityapp.decrypt.DecryptService;
import in.hatio.encryptionutilityapp.api_v1.crypto.decryptDTO.DecryptResponseDTO;
import in.hatio.encryptionutilityapp.api_v1.crypto.encryptDTO.EncryptRequestDTO;
import in.hatio.encryptionutilityapp.encrypt.EncryptService;
import in.hatio.encryptionutilityapp.api_v1.crypto.encryptDTO.EncryptResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(Route.V1_NAMESPACE)
public class CryptoController extends BaseController {
    private final EncryptService encryptService;
    private final DecryptService decryptService;

    public CryptoController(EncryptService encryptService, DecryptService decryptService) {
        this.encryptService = encryptService;
        this.decryptService = decryptService;
    }

     @PostMapping(Route.ENCRYPT)
     public ResponseEntity<GenericSuccessResponseDTO<EncryptResponseDTO>>encrypt(@Valid @RequestBody EncryptRequestDTO request)throws GenericException {
        String username=getAuthenticatedUsername();
        return createSuccessResponse(SuccessMessage.ENCRYPT,encryptService.encrypt(request,username));
    }

    @PostMapping(Route.DECRYPT)
    public ResponseEntity<GenericSuccessResponseDTO<DecryptResponseDTO>> decrypt(@Valid @RequestBody DecryptRequestDTO request)throws GenericException{
        String username=getAuthenticatedUsername();
        return createSuccessResponse(SuccessMessage.DECRYPT,decryptService.decrypt(request,username));
    }
}

