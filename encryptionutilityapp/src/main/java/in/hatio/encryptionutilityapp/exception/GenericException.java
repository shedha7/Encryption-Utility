package in.hatio.encryptionutilityapp.exception;

public class GenericException extends Exception {

    private final String defaultMessage;
    private final String code;
    private final int status;

    public GenericException(GenericErrorCode genericErrorCode){
        super(genericErrorCode.getDefaultMessage());
        this.defaultMessage= genericErrorCode.getDefaultMessage();
        this.code= genericErrorCode.getCode();
        this.status= genericErrorCode.getStatus();
    }

    public String getDefaultMessage() {
        return defaultMessage;
    }
    public String getCode(){
        return code;
    }
    public int getStatus() {
        return status;
    }
}
