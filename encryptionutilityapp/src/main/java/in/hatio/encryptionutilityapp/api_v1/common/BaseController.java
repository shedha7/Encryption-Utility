package in.hatio.encryptionutilityapp.api_v1.common;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public abstract class BaseController {
    public <T> ResponseEntity<GenericSuccessResponseDTO<T>> createSuccessResponse(String message, T data){
        return ResponseEntity.ok(new GenericSuccessResponseDTO<T>("Success",message,data));

    }
    public String getAuthenticatedUsername(){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null){
            throw new RuntimeException("INVALID CREDENTIALS");
        }
        return authentication.getName();
    }
}
