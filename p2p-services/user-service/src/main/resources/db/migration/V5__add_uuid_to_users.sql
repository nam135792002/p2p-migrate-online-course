-- Add UUID column to users table
ALTER TABLE users
ADD COLUMN uuid UUID NOT NULL DEFAULT gen_random_uuid();

-- Ensure UUID values are unique
ALTER TABLE users
ADD CONSTRAINT uk_users_uuid UNIQUE (uuid);
