package in.hatio.encryptionutilityapp.exception;

public enum GenericErrorCode {
    AUTHENTICATION_ERROR("Invalid credentials", "ENC001",401),
    EMAIL_REDUNDANCY("Email already exists","ENC002",400),
    USERNAME_REDUNDANCY("Username already exists","ENC003",400),

    APPLICATION_ERROR("Application not found","ENC004",400),
    JOSE_ERROR("Encryption failed","ENC005",400),
    PARSE_ERROR("Parsing error","ENC006",400),
    SIGNATURE_ERROR("Invalid signature","ENC007",400),
    PAYLOAD_ERROR("Encrypted payload missing","ENC008",400),
    INTERNAL_SERVER_ERROR("Internal server error","ENC009",500),
    ENVIRONMENT_ERROR("Environment not found","ENC010",400),

    APPLICATION_EXISTS("Application already exist","EXC001",400),
    ENVIRONMENT_EXISTS("Environment already exist","EXC002",400),

    USERNAME_MANDATORY("Username is mandatory","MAN001",400),
    EMAIL_MANDATORY("Email is mandatory","MAN002",400),
    PASSWORD_MANDATORY("Password is mandatory","MAN003",400),
    APPLICATION_ID_MANDATORY("app_id is mandatory","MAN004",400),
    ENVIRONMENT_ID_MANDATORY("env_id is mandatory","MAN005",400),
    ENVIRONMENT_NAME_MANDATORY("env_name is mandatory","MAN006",400),
    PAYLOAD_MANDATORY("Payload is mandatory","MAN007",400);


    private final String defaultMessage;
    private final String code;
    private final int status;


    GenericErrorCode(String defaultMessage, String code , int status) {
        this.defaultMessage=defaultMessage;
        this.code=code;
        this.status=status;
    }

    public String getDefaultMessage() {
        return defaultMessage;
    }

    public String getCode() {
        return code;
    }

    public int getStatus() {
        return status;
    }
}
