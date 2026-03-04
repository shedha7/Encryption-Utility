    package in.hatio.encryptionutilityapp.user;

    import jakarta.persistence.*;


    @Entity
    @Table(name = "USER_KEYS")
    public class UserKeyEntity {
        @Id
        @Column(name="id",nullable=false,updatable = false,length=36)
        private String id;

        @Column(name="key_id",nullable=false)
        private String keyId;

        @Column(name="user_id",nullable=false)
        private String userId;

        @Column(name="app_id",nullable=false)
        private String appId;

        @Column(name="env_id",nullable=false)
        private String envId;

        @Column(name="encryption_key",nullable=false)
        private String encryptionKeyEnc;

        @Column(name="signing_key",nullable=false)
        private String signingKeyEnc;

        protected UserKeyEntity() {
        }

        public String getId() {
            return id;
        }

        public String getKeyId() {
            return keyId;
        }

        public String getUserId() {
            return userId;
        }

        public String getAppId() {
            return appId;
        }

        public String getEnvId() {
            return envId;
        }

        public String getEncryptionKey() {
            return encryptionKeyEnc;
        }

        public String getSigningKey() {
            return signingKeyEnc;
        }
    }
