package in.hatio.encryptionutilityapp.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface UserKeyRepository extends JpaRepository<UserKeyEntity, UUID> {
    Optional<UserKeyEntity> findByAppIdAndEnvId(String appId, String envId);
}

