CREATE TABLE just_testing (
                       id BIGSERIAL PRIMARY KEY,

                       name VARCHAR(100) NOT NULL,
                       description VARCHAR(500),
                       active BOOLEAN NOT NULL DEFAULT TRUE,

                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP
);