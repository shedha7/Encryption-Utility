package in.hatio.encryptionutilityapp.api_v1.common;

public record GenericSuccessResponseDTO<T>(
        String status,
        String message,
        T data
) {
}
