package in.hatio.encryptionutilityapp.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class ErrorResponseHandler {


    public ResponseEntity<ErrorResponseIDTO> createErrorResponse(String defaultMessage, String code, HttpStatus httpStatus) {
        return ResponseEntity
                .status(httpStatus)
                .body(new ErrorResponseDTO(defaultMessage,code,httpStatus.value()));
    }
}
