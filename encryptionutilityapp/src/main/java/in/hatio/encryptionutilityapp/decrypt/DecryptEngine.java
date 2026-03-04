package in.hatio.encryptionutilityapp.decrypt;


import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEDecrypter;
import com.nimbusds.jose.JWEObject;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.crypto.DirectDecrypter;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.SignedJWT;
import in.hatio.encryptionutilityapp.exception.GenericException;
import org.springframework.stereotype.Component;

import java.text.ParseException;

import static in.hatio.encryptionutilityapp.exception.GenericErrorCode.*;

@Component
public class DecryptEngine {
    public String verifyAndDecrypt(String signedEncryptedData, String encryptionKey, String signingKey) throws GenericException {

        try{
            SignedJWT signedJWT= SignedJWT.parse(signedEncryptedData);

            JWSVerifier verifier= new MACVerifier(signingKey.getBytes());

            if(!signedJWT.verify(verifier)){
                throw new GenericException(SIGNATURE_ERROR);}

                String encryptedPayload = signedJWT.getJWTClaimsSet()
                                .getStringClaim("data");
                if (encryptedPayload == null || encryptedPayload.isBlank()) {
                throw new GenericException(PAYLOAD_ERROR);
            }

                JWEObject jweObject = JWEObject.parse(encryptedPayload);

                JWEDecrypter decrypter =
                        new DirectDecrypter(encryptionKey.getBytes());

                jweObject.decrypt(decrypter);

                return jweObject.getPayload().toString();
        } catch (JOSEException e) {
                throw new GenericException(JOSE_ERROR);
            } catch (ParseException e) {
            throw new GenericException(PARSE_ERROR);
        }
        }
    }
