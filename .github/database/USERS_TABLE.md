# `users` Table

## Purpose

`p2p_user.users` stores user account details and the role assigned to each
account.

## Columns

| Column | PostgreSQL type | Nullability | Default | Constraints / meaning |
|---|---|---|---|---|
| `id` | `BIGSERIAL` | Not null | Generated sequence value | Primary key. |
| `uuid` | `UUID` | Not null | `gen_random_uuid()` | Unique user identifier, constrained by `uk_users_uuid`. |
| `full_name` | `VARCHAR(254)` | Not null | None | User's full name. |
| `username` | `VARCHAR(45)` | Not null | None | Username. The database does not enforce uniqueness. |
| `email` | `VARCHAR(254)` | Not null | None | Unique email address. |
| `phone_number` | `VARCHAR(11)` | Not null | None | Unique phone number, up to 11 characters. |
| `enabled` | `BOOLEAN` | Not null | `TRUE` | Whether the account is enabled. |
| `password` | `VARCHAR(255)` | Not null | None | Credential value. The database does not enforce hashing. |
| `reset_password_token` | `VARCHAR(30)` | Nullable | `NULL` | Optional password-reset token. |
| `verification_code` | `VARCHAR(64)` | Nullable | `NULL` | Optional verification code. |
| `photo` | `VARCHAR(254)` | Nullable | `NULL` | Optional photo reference or value. |
| `role_id` | `SMALLINT` | Not null | None | Foreign key referencing `roles.id`. |
| `created_at` | `TIMESTAMPTZ` | Not null | `NOW()` | Creation timestamp. |
| `updated_at` | `TIMESTAMPTZ` | Not null | `NOW()` | Initial update timestamp; no automatic update behavior is defined in the database. |

## Relationship to roles

Every user must reference one existing role through `role_id`. Multiple users
can have the same role. This is a many-users-to-one-role relationship, not a
many-to-many relationship.

The foreign key is named `fk_users_role`. It has no explicit `ON DELETE` action,
so PostgreSQL's default behavior applies.

## Constraints and behavior

- `id` is the primary key.
- `uuid`, `email`, and `phone_number` are unique.
- `username` is not unique at the database level.
- `role_id` cannot be null and must match an existing `roles.id`.
- `created_at` and `updated_at` receive defaults on insert. The database does
  not automatically change `updated_at` when a row is updated.
- The database does not enforce that the value stored in `password` is hashed.

## Current request model

The current `AddUserRequest` class has no fields and does not define a mapping
to the columns in this table.
