package in.hatio.encryptionutilityapp.decrypt;

import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.crypto.decryptDTO.DecryptRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.crypto.decryptDTO.DecryptResponseDTO;

public interface DecryptService {
    DecryptResponseDTO decrypt(DecryptRequestDTO request, String username)throws GenericException;
}
