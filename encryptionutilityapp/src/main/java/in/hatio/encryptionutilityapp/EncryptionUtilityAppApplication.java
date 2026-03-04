package in.hatio.encryptionutilityapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class EncryptionUtilityAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(EncryptionUtilityAppApplication.class, args);
	}

}
