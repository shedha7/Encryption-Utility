package in.hatio.encryptionutilityapp.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "secure")
public record KeyConfig(
        String encryptionKey,
        String signingKey
) {
}
