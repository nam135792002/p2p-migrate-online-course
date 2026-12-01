-- Create users table
CREATE TABLE users (
    id                   BIGSERIAL      PRIMARY KEY,
    full_name            VARCHAR(254)   NOT NULL,
    username             VARCHAR(45)    NOT NULL,
    email                VARCHAR(254)   NOT NULL UNIQUE,
    phone_number         VARCHAR(11)    NOT NULL UNIQUE,
    enabled              BOOLEAN        NOT NULL DEFAULT TRUE,
    password             VARCHAR(255)   NOT NULL,
    reset_password_token VARCHAR(30)    DEFAULT NULL,
    verification_code    VARCHAR(64)    DEFAULT NULL,
    photo                VARCHAR(254)   DEFAULT NULL,
    role_id              SMALLINT       NOT NULL,
    created_at           TIMESTAMPTZ    NOT NULL DEFAULT NOW(),
    updated_at           TIMESTAMPTZ    NOT NULL DEFAULT NOW(),

    -- Foreign key
    CONSTRAINT fk_users_role
        FOREIGN KEY (role_id)
        REFERENCES roles(id)
);
