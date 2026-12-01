-- Create roles table
CREATE TABLE roles (
    id   SMALLSERIAL   PRIMARY KEY,
    name VARCHAR(255)  NOT NULL UNIQUE
);