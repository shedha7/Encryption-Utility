package in.hatio.encryptionutilityapp.user;

import java.util.Optional;

public interface UserService {
    Optional<UserEntity> findByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    void save(UserEntity user);
}
