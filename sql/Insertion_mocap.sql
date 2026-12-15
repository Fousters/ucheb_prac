INSERT INTO project (title, client, start_date, deadline, budget) VALUES
    ('Cyber Odyssey', 'DreamForge Studio', '2026-09-01', '2027-03-01', 2500000.00);

INSERT INTO actor (full_name, height, weight, experience_years, specialization, contact_info, is_available) VALUES
    ('Иванов И.И.', 180.0, 75.0, 5, 'трюки', 'ivanov@mail.ru', TRUE),
    ('Петров П.П.', 175.0, 70.0, 3, 'мимика', 'petrov@mail.ru', TRUE),
    ('Сидорова А.А.', 165.0, 55.0, 7, 'танцы', 'sidorova@mail.ru', FALSE),
    ('Козлов К.К.', 185.0, 80.0, 4, 'трюки', 'kozlov@mail.ru', TRUE);

INSERT INTO employee (full_name, role, email) VALUES
    ('Смирнов А.В.', 'Режиссёр', 'smirnov@studio.ru'),
    ('Попов Д.С.', 'Инженер', 'popov@studio.ru');

INSERT INTO capture_session (session_date, duration_hours, studio_room, id_project, id_director, id_engineer, id_actor)
VALUES ('2026-10-05 10:00:00', 4.0, 'Студия А', 1, 1, 2, 1);

INSERT INTO animation (animation_name, animation_type, duration_seconds, file_format, id_project, id_actor, id_session, id_status) VALUES
    ('Run_Forward_01', 'локомоция', 5.0, 'FBX', 1, 1, 1, 1),
    ('Fight_Punch_01', 'боевая', 3.5, 'FBX', 1, 1, 1, 2),
    ('Walk_Slow_01', 'локомоция', 4.0, 'BVH', 1, 2, NULL, 1);

-- Ошибка FOREIGN KEY: несуществующий актёр
INSERT INTO animation (animation_name, animation_type, duration_seconds, file_format, id_project, id_actor, id_status)
VALUES ('Test', 'локомоция', 1.0, 'FBX', 1, 999, 1);
-- ERROR: insert or update on table "animation" violates foreign key constraint

-- Ошибка CHECK: отрицательная длительность
INSERT INTO animation (animation_name, animation_type, duration_seconds, file_format, id_project, id_actor, id_status)
VALUES ('Test', 'локомоция', -5.0, 'FBX', 1, 1, 1);
-- ERROR: new row for relation "animation" violates check constraint

-- Ошибка CHECK: дедлайн раньше старта
INSERT INTO project (title, client, start_date, deadline, budget)
VALUES ('Test', 'Dev', '2027-01-01', '2026-01-01', 100000);
-- ERROR: new row for relation "project" violates check constraint "chk_project_dates"