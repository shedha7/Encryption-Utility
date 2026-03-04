package in.hatio.encryptionutilityapp.encrypt;

import in.hatio.encryptionutilityapp.exception.GenericException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;


@ExtendWith(MockitoExtension.class)
public class EncryptEngineTest {
    EncryptEngine encryptEngine = new EncryptEngine();
    String payload="hello";
    String encryptionKey="12345678901234567890123456789012";
    String signingKey="12345678901234567890123456789013";

    @Test
    void shouldReturnEncryptedText() throws GenericException {
        String result = encryptEngine.encryptAndSign(payload,encryptionKey,signingKey);
        assertNotNull(result);
    }

    @Test
    void shouldThrowExceptionWhenEncryptionKeyInvalid(){
        assertThrows(GenericException.class,()->encryptEngine.encryptAndSign(payload,"wrong-encryption-key",signingKey));
    }

    @Test
    void shouldThrowExceptionWhenSigningKeyInvalid(){
        assertThrows(GenericException.class,()->encryptEngine.encryptAndSign(payload,encryptionKey,"wrong-signing-key"));
    }
}
