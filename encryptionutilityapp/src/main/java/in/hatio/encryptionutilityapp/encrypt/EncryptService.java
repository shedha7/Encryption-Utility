package in.hatio.encryptionutilityapp.encrypt;


import in.hatio.encryptionutilityapp.exception.GenericException;
import in.hatio.encryptionutilityapp.api_v1.crypto.encryptDTO.EncryptRequestDTO;
import in.hatio.encryptionutilityapp.api_v1.crypto.encryptDTO.EncryptResponseDTO;

public interface EncryptService {
    EncryptResponseDTO encrypt(EncryptRequestDTO request, String username) throws GenericException;
}
