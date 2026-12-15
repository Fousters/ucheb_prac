-- TC-4.1: несуществующий актёр
INSERT INTO animation (animation_name, animation_type, duration_seconds, 
                       file_format, id_project, id_actor, id_status)
VALUES ('Test_Anim', 'locomotion', 2.0, 'FBX', 1, 999, 1);
-- ERROR: insert or update on table "animation" violates foreign key 
-- constraint "fk_animation_actor"
-- DETAIL: Key (id_actor)=(999) is not present in table "actor".

-- TC-4.2: отрицательная длительность анимации
INSERT INTO animation (animation_name, animation_type, duration_seconds, 
                       file_format, id_project, id_actor, id_status)
VALUES ('Test_Anim', 'locomotion', -5.0, 'FBX', 1, 1, 1);
-- ERROR: new row for relation "animation" violates check constraint 
-- "animation_duration_seconds_check"

-- TC-4.3: дедлайн раньше даты начала проекта
INSERT INTO project (title, client, start_date, deadline, budget)
VALUES ('Test_Project', 'TestClient', '2027-01-01', '2026-01-01', 100000);
-- ERROR: new row for relation "project" violates check constraint 
-- "chk_project_dates"

-- TC-4.4: дублирование названия статуса
INSERT INTO status (status_name, description, sequence_order)
VALUES ('Готово', 'Повторный статус', 7);
-- ERROR: duplicate key value violates unique constraint "status_status_name_key"

-- TC-4.5: каскадное удаление проекта вместе со связанными анимациями
DELETE FROM project WHERE id_project = 1;
-- Успешно: связанные записи в animation удалены автоматически 
-- (ON DELETE CASCADE)

-- TC-4.6: попытка удаления актёра, на которого ссылается capture_session
DELETE FROM actor WHERE id_actor = 1;
-- ERROR: update or delete on table "actor" violates foreign key constraint 
-- "fk_session_actor" on table "capture_session"
-- DETAIL: Key (id_actor)=(1) is still referenced from table "capture_session".

-- TC-4.7: отрицательный рост актёра
INSERT INTO actor (full_name, height, weight, experience_years, 
                   specialization, is_available)
VALUES ('Тестовый Актёр', -180, 75, 5, 'трюки', TRUE);
-- ERROR: new row for relation "actor" violates check constraint 
-- "actor_height_check"

-- TC-4.8: обнуление ссылки на сессию
UPDATE animation SET id_session = NULL WHERE id_animation = 1;
-- Успешно: поле id_session допускает NULL-значения