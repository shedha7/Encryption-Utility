package in.hatio.encryptionutilityapp.exception;

public record ErrorResponseDTO(
        String message,
        String code,
        int status) implements ErrorResponseIDTO{

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public int getStatus() {
        return status;
    }
}
