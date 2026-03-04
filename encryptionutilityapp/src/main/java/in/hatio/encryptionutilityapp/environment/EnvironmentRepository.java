package in.hatio.encryptionutilityapp.environment;

import in.hatio.encryptionutilityapp.application.ApplicationEntity;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnvironmentRepository extends JpaRepository <EnvironmentEntity, String>{
    List<EnvironmentEntity> findByApplication(ApplicationEntity application);
    Optional<EnvironmentEntity> findByEnvId(String envId);
    boolean existsByEnvName(String s);
}
