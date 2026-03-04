package in.hatio.encryptionutilityapp.application;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository <ApplicationEntity, String>{
    Optional<ApplicationEntity> findByAppId(String appId);
    List<ApplicationEntity> findByUserId(String userId);
    boolean existsByAppName(String appName);
}
