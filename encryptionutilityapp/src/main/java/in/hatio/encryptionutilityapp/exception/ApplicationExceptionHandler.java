package in.hatio.encryptionutilityapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;



@ControllerAdvice
public class ApplicationExceptionHandler {
    private final ErrorResponseHandler errorResponseHandler;

    public ApplicationExceptionHandler(ErrorResponseHandler errorResponseHandler) {
        this.errorResponseHandler = errorResponseHandler;
    }

    @ExceptionHandler(GenericException.class)
    public ResponseEntity<ErrorResponseIDTO> handleGenericException(GenericException exception){
        HttpStatus httpStatus= HttpStatus.resolve(exception.getStatus());
        return errorResponseHandler.createErrorResponse(exception.getDefaultMessage(),exception.getCode(),httpStatus);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseIDTO> handleValidationException(MethodArgumentNotValidException ex){
        FieldError fieldError = ex.getBindingResult().getFieldError();

        GenericErrorCode errorCode = GenericErrorCode.valueOf(fieldError.getDefaultMessage());
        HttpStatus httpStatus= HttpStatus.resolve(errorCode.getStatus());
        return errorResponseHandler.createErrorResponse(errorCode.getDefaultMessage(),errorCode.getCode(),httpStatus);
    }



}
