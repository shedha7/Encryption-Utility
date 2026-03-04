package in.hatio.encryptionutilityapp.decrypt;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.DirectEncrypter;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.SignedJWT;
import in.hatio.encryptionutilityapp.exception.GenericException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class DecryptEngineTest {

    String payload="hello";
    String encryptionKey="12345678901234567890123456789012";
    String signingKey="12345678901234567890123456789013";

    DecryptEngine decryptEngine=new DecryptEngine();


    @Test
    void shouldDecryptWhenSignedJwtProvided() throws JOSEException, GenericException {
        JWEHeader header= new JWEHeader(
                JWEAlgorithm.DIR,
                EncryptionMethod.A256GCM
        );
        JWEObject jweObject=new JWEObject(
                header,
                new Payload(payload)
        );
        JWEEncrypter encrypter= new DirectEncrypter(encryptionKey.getBytes());

         jweObject.encrypt(encrypter);
         String encryptedPayload =jweObject.serialize();

        JWSHeader headers=new JWSHeader(JWSAlgorithm.HS256);
        SignedJWT signedJWT=new SignedJWT(
                headers,
                new com.nimbusds.jwt.JWTClaimsSet.Builder().claim("data", encryptedPayload).build()
        );

        JWSSigner signer= new MACSigner(signingKey.getBytes());
        signedJWT.sign(signer);
        String signedData= signedJWT.serialize();

        String result = decryptEngine.verifyAndDecrypt(signedData,encryptionKey,signingKey);
        assertEquals(payload,result);
    }

    @Test
    void shouldThrowExceptionWhenSignatureWrong() throws JOSEException {
        String wrongSigningKey="12345678901234567890123456789012";
        JWEHeader header= new JWEHeader(
                JWEAlgorithm.DIR,
                EncryptionMethod.A256GCM
        );
        JWEObject jweObject=new JWEObject(
                header,
                new Payload(payload)
        );
        JWEEncrypter encrypter= new DirectEncrypter(encryptionKey.getBytes());

        jweObject.encrypt(encrypter);
        String encryptedPayload =jweObject.serialize();

        JWSHeader headers=new JWSHeader(JWSAlgorithm.HS256);
        SignedJWT signedJWT=new SignedJWT(
                headers,
                new com.nimbusds.jwt.JWTClaimsSet.Builder().claim("data", encryptedPayload).build()
        );

        JWSSigner signer= new MACSigner(wrongSigningKey.getBytes());
        signedJWT.sign(signer);
        String signedData= signedJWT.serialize();

        assertThrows(GenericException.class,()-> decryptEngine.verifyAndDecrypt(signedData,encryptionKey,signingKey));
    }

    @Test
    void shouldThrowExceptionWhenPayloadMissing() throws JOSEException {
        JWSHeader headers=new JWSHeader(JWSAlgorithm.HS256);
        SignedJWT signedJWT=new SignedJWT(
                headers,
                new com.nimbusds.jwt.JWTClaimsSet.Builder().build()
        );

        JWSSigner signer= new MACSigner(signingKey.getBytes());
        signedJWT.sign(signer);
        String signedData= signedJWT.serialize();

        assertThrows(GenericException.class,()->decryptEngine.verifyAndDecrypt(signedData,encryptionKey,signingKey));
    }

}
