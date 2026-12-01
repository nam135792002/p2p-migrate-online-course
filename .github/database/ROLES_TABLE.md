# `roles` Table

## Purpose

`p2p_user.roles` stores the role names that can be assigned to users.

## Columns

| Column | PostgreSQL type | Nullability | Default | Constraints / meaning |
|---|---|---|---|---|
| `id` | `SMALLSERIAL` | Not null | Generated sequence value | Primary key. `SMALLSERIAL` is a small integer with an associated sequence. |
| `name` | `VARCHAR(255)` | Not null | None | Unique role name. |

## Role names

The application currently uses these role names:

- `ROLE_ADMIN`
- `ROLE_INSTRUCTOR`
- `ROLE_USER`

Treat role names as exact, case-sensitive identifiers. The database does not
restrict `name` to only these values.

## Relationship to users

The `users` table references `roles.id` through its non-null `role_id` column.
One role can be assigned to multiple users, while each user references one role.
There is no join table.

## Constraints and behavior

- `id` is the primary key.
- `name` must be unique and cannot be null.
- The database does not define a check constraint for the allowed role names.
- Deleting a role referenced by a user is restricted by the foreign key's
  default PostgreSQL behavior.
