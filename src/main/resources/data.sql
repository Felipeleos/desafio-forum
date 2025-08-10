INSERT INTO course (id, name) VALUES (1, 'Java');
INSERT INTO users (id, username, password, name) VALUES (1, 'eric', '$2a$10$7q6s/8Kkq3sQW6mF1Q0feu1zYwI7e1uGQfP0b5K0S8c1Gv6o8hZPS', 'Eric');
INSERT INTO topic (id, title, message, created_at, author_id, course_id) VALUES (1, 'Como uso Spring?', 'Alguém pode me explicar?', CURRENT_TIMESTAMP, 1, 1);
