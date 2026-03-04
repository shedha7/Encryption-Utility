package in.hatio.encryptionutilityapp.environment;

import in.hatio.encryptionutilityapp.application.ApplicationEntity;
import jakarta.persistence.*;

@Entity
@Table(name="ENVIRONMENTS")
public class EnvironmentEntity {
    @Id
    @Column(name = "id", length = 36)
    private String id;

    @Column(name = "env_id", length = 100, nullable = false)
    private String envId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_id", nullable = false)
    private ApplicationEntity application;

    @Column(name = "env_name", length = 50, nullable = false)
    private String envName;

    public EnvironmentEntity() {
    }

    public String getId() {
        return id;
    }

    public String getEnvId() {
        return envId;
    }

    public ApplicationEntity getApplication() {
        return application;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setEnvId(String envId) {
        this.envId = envId;
    }

    public void setApplication(ApplicationEntity application) {
        this.application = application;
    }

    public void setEnvName(String envName) {
        this.envName = envName;
    }

    public String getEnvName() {
        return envName;
    }

}
