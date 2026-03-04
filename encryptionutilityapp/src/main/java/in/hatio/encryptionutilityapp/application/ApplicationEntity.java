package in.hatio.encryptionutilityapp.application;

import in.hatio.encryptionutilityapp.user.UserEntity;
import jakarta.persistence.*;

@Entity
@Table(name="APPLICATIONS")
public class ApplicationEntity {
    @Id
    @Column(name = "id", length = 36)
    private String id;

    @Column(name = "app_id", length = 100, nullable = false)
    private String appId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "app_name", length = 150, nullable = false)
    private String appName;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "scheme", length = 50, nullable = false)
    private String scheme;

    public ApplicationEntity() {
    }

    public String getId() {
        return id;
    }

    public String getAppId() {
        return appId;
    }

    public UserEntity getUser() {
        return user;
    }

    public String getAppName() {
        return appName;
    }

    public String getDescription() {
        return description;
    }

    public String getScheme() {
        return scheme;

    }
    public void setId(String id) {
        this.id = id;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }


}
