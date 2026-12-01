-- Initialize users data
INSERT INTO users (
    full_name,
    username,
    email,
    phone_number,
    enabled,
    password,
    role_id
)
VALUES
    (
        'Nguyen Van A',
        'nguyenvana',
        'vana@example.com',
        '0901234567',
        FALSE,
        '$2a$10$exampleBcryptHashForUserA',
        (SELECT id FROM roles WHERE name = 'ROLE_USER')
    ),
    (
        'Tran Van B',
        'tranvanb',
        'vanb@example.com',
        '0912345678',
        TRUE,
        '$2a$10$exampleBcryptHashForAdminB',
        (SELECT id FROM roles WHERE name = 'ROLE_ADMIN')
    ),
    (
        'Le Van C',
        'levanc',
        'vanc@example.com',
        '0923456789',
        TRUE,
        '$2a$10$exampleBcryptHashForInstructorC',
        (SELECT id FROM roles WHERE name = 'ROLE_INSTRUCTOR')
    );
