-- liquibase formatted sql

-- changeset jose:001-users
CREATE TABLE USERS (
                       id                VARCHAR2(36) PRIMARY KEY,
                       user_id           VARCHAR2(100) NOT NULL,
                       username          VARCHAR2(100) NOT NULL,
                       email             VARCHAR2(255) NOT NULL,
                       password_hash     VARCHAR2(255) NOT NULL,
                       reset_token       VARCHAR2(255),
                       reset_token_expiry TIMESTAMP,

                       CONSTRAINT uq_users_user_id UNIQUE (user_id),
                       CONSTRAINT uq_users_username UNIQUE (username),
                       CONSTRAINT uq_users_email UNIQUE (email)
);

-- changeset jose:002-applications
CREATE TABLE APPLICATIONS (
                              id          VARCHAR2(36) PRIMARY KEY,
                              app_id      VARCHAR2(100) NOT NULL,
                              user_id     VARCHAR2(36) NOT NULL,
                              app_name    VARCHAR2(150) NOT NULL,
                              description VARCHAR2(500),
                              scheme      VARCHAR2(50) NOT NULL,

                              CONSTRAINT uq_applications_app_id UNIQUE (app_id),
                              CONSTRAINT fk_applications_user
                                  FOREIGN KEY (user_id) REFERENCES USERS(id)
);
-- changeset jose:003-environments
CREATE TABLE ENVIRONMENTS (
                              id        VARCHAR2(36) PRIMARY KEY,
                              env_id    VARCHAR2(100) NOT NULL,
                              app_id    VARCHAR2(36) NOT NULL,
                              env_name  VARCHAR2(50) NOT NULL,

                              CONSTRAINT uq_env_app UNIQUE (env_id, app_id),
                              CONSTRAINT fk_env_app
                                  FOREIGN KEY (app_id) REFERENCES APPLICATIONS(id)
);

CREATE TABLE USER_KEYS (
                           id              VARCHAR2(36) PRIMARY KEY,
                           key_id          VARCHAR2(100) NOT NULL,
                           user_id         VARCHAR2(36) NOT NULL,
                           app_id          VARCHAR2(36) NOT NULL,
                           env_id          VARCHAR2(36) NOT NULL,
                           encryption_key  VARCHAR2(500) NOT NULL,
                           signing_key     VARCHAR2(500) NOT NULL,

                           CONSTRAINT uq_user_keys_app_env UNIQUE (app_id, env_id),
                           CONSTRAINT fk_user_keys_user
                               FOREIGN KEY (user_id) REFERENCES USERS(id),
                           CONSTRAINT fk_user_keys_app
                               FOREIGN KEY (app_id) REFERENCES APPLICATIONS(id),
                           CONSTRAINT fk_user_keys_env
                               FOREIGN KEY (env_id) REFERENCES ENVIRONMENTS(id)
);
