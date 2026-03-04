package in.hatio.encryptionutilityapp.encrypt;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.DirectEncrypter;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.SignedJWT;
import com.nimbusds.jose.Payload;
import in.hatio.encryptionutilityapp.exception.GenericException;
import org.springframework.stereotype.Component;

import static in.hatio.encryptionutilityapp.exception.GenericErrorCode.JOSE_ERROR;

@Component
public class EncryptEngine {
    public String encryptAndSign(String payload, String encryptionKey, String signingKeyEnc) throws GenericException {
        try {
            String encryptedPayload = encrypt(payload, encryptionKey);
            return sign(encryptedPayload,signingKeyEnc);
        } catch (JOSEException e){
            throw new GenericException(JOSE_ERROR);
        }
    }

    private String encrypt(String payload, String encryptionKey) throws JOSEException {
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
        return jweObject.serialize();
    }

    private String sign(String encryptedPayload, String signingKeyEnc) throws JOSEException {
        JWSHeader header=new JWSHeader(JWSAlgorithm.HS256);
        SignedJWT signedJWT=new SignedJWT(
                header,
                new com.nimbusds.jwt.JWTClaimsSet.Builder().claim("data", encryptedPayload).build()
        );

        JWSSigner signer= new MACSigner(signingKeyEnc.getBytes());
        signedJWT.sign(signer);
        return signedJWT.serialize();

    }
}
