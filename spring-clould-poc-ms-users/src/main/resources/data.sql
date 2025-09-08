INSERT INTO roles (name) VALUES('ROLE_USER');
INSERT INTO roles (name) VALUES('ROLE_ADMIN');

INSERT INTO users (username, password, email, enabled)
VALUES('user1', '$2a$10$BFZkwZ4L/TA.DLueDuAfDuWJ3b9OUC3zIMhX8ZKMn/zZXBIcSYDWi', 'user1@testing.com', true);

INSERT INTO users_roles (role_id, user_id)
VALUES (1, 1);

INSERT INTO users (username, password, email, enabled)
VALUES('user2', '$2a$10$BFZkwZ4L/TA.DLueDuAfDuWJ3b9OUC3zIMhX8ZKMn/zZXBIcSYDWi', 'user2@testing.com', true);

INSERT INTO users_roles (role_id, user_id)
VALUES (2, 2);
