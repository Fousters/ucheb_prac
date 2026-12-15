--DROP TABLE IF EXISTS session_participant;
--DROP TABLE IF EXISTS project_member;
--DROP TABLE IF EXISTS equipment_usage;
--DROP TABLE IF EXISTS casting;
--DROP TABLE IF EXISTS animation;
--DROP TABLE IF EXISTS capture_session;
--DROP TABLE IF EXISTS status;
--DROP TABLE IF EXISTS equipment;
--DROP TABLE IF EXISTS employee;
--DROP TABLE IF EXISTS actor;
--DROP TABLE IF EXISTS project;


-- 1. PROJECT
CREATE TABLE project (
    id_project      SERIAL PRIMARY KEY,
    title           VARCHAR(255) NOT NULL,
    client          VARCHAR(255) NOT NULL,
    start_date      DATE NOT NULL,
    deadline        DATE NOT NULL,
    budget          NUMERIC(12, 2) NOT NULL CHECK (budget >= 0),
    CONSTRAINT chk_project_dates CHECK (deadline >= start_date)
);

-- 2. ACTOR
CREATE TABLE actor (
    id_actor        SERIAL PRIMARY KEY,
    full_name       VARCHAR(150) NOT NULL,
    height          NUMERIC(5, 2) NOT NULL CHECK (height > 0),
    weight          NUMERIC(5, 2) NOT NULL CHECK (weight > 0),
    experience_years INTEGER NOT NULL CHECK (experience_years >= 0),
    specialization  VARCHAR(100) NOT NULL,
    contact_info    VARCHAR(255),
    is_available    BOOLEAN NOT NULL DEFAULT TRUE
);

-- 3. EMPLOYEE
CREATE TABLE employee (
    id_employee     SERIAL PRIMARY KEY,
    full_name       VARCHAR(150) NOT NULL,
    role            VARCHAR(100) NOT NULL,
    email           VARCHAR(255) NOT NULL UNIQUE
);

-- 4. EQUIPMENT
CREATE TABLE equipment (
    id_equipment    SERIAL PRIMARY KEY,
    equipment_name  VARCHAR(150) NOT NULL,
    equipment_type  VARCHAR(50) NOT NULL,
    accuracy_mm     NUMERIC(5, 2),
    sample_rate_hz  INTEGER,
    is_available    BOOLEAN NOT NULL DEFAULT TRUE
);

-- 5. STATUS (сразу заполняем справочник)
CREATE TABLE status (
    id_status       SERIAL PRIMARY KEY,
    status_name     VARCHAR(50) NOT NULL UNIQUE,
    description     TEXT,
    sequence_order  INTEGER NOT NULL UNIQUE CHECK (sequence_order > 0)
);

INSERT INTO status (status_name, description, sequence_order) VALUES
    ('Запланировано', 'Анимация запланирована к съёмке', 1),
    ('Снято', 'Сырые данные захвачены', 2),
    ('В обработке', 'Идёт процесс клининга и солвинга', 3),
    ('Очищено', 'Данные очищены от шумов', 4),
    ('Ретаргетинг', 'Анимация переносится на финальный риг', 5),
    ('Готово', 'Ассет передан заказчику', 6);

-- 6. CAPTURE_SESSION (зависит от project, employee, actor)
CREATE TABLE capture_session (
    id_session      SERIAL PRIMARY KEY,
    session_date    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    duration_hours  NUMERIC(4, 2) NOT NULL CHECK (duration_hours > 0),
    studio_room     VARCHAR(50),
    id_project      INTEGER NOT NULL,
    id_director     INTEGER NOT NULL,
    id_engineer     INTEGER NOT NULL,
    id_actor        INTEGER NOT NULL,
    CONSTRAINT fk_session_project
        FOREIGN KEY (id_project) REFERENCES project (id_project) ON DELETE CASCADE,
    CONSTRAINT fk_session_director
        FOREIGN KEY (id_director) REFERENCES employee (id_employee) ON DELETE RESTRICT,
    CONSTRAINT fk_session_engineer
        FOREIGN KEY (id_engineer) REFERENCES employee (id_employee) ON DELETE RESTRICT,
    CONSTRAINT fk_session_actor
        FOREIGN KEY (id_actor) REFERENCES actor (id_actor) ON DELETE RESTRICT
);

-- 7. ANIMATION (зависит от project, actor, capture_session, status)
CREATE TABLE animation (
    id_animation    SERIAL PRIMARY KEY,
    animation_name  VARCHAR(255) NOT NULL,
    animation_type  VARCHAR(50) NOT NULL,
    duration_seconds NUMERIC(6, 2) NOT NULL CHECK (duration_seconds > 0),
    description     TEXT,
    file_path       VARCHAR(500),
    file_format     VARCHAR(20) NOT NULL,
    id_project      INTEGER NOT NULL,
    id_actor        INTEGER NOT NULL,
    id_session      INTEGER,
    id_status       INTEGER NOT NULL,
    CONSTRAINT fk_animation_project
        FOREIGN KEY (id_project) REFERENCES project (id_project) ON DELETE CASCADE,
    CONSTRAINT fk_animation_actor
        FOREIGN KEY (id_actor) REFERENCES actor (id_actor) ON DELETE RESTRICT,
    CONSTRAINT fk_animation_session
        FOREIGN KEY (id_session) REFERENCES capture_session (id_session) ON DELETE SET NULL,
    CONSTRAINT fk_animation_status
        FOREIGN KEY (id_status) REFERENCES status (id_status) ON DELETE RESTRICT
);

-- 8. CASTING (actor - project)
CREATE TABLE casting (
    id_actor        INTEGER NOT NULL,
    id_project      INTEGER NOT NULL,
    is_approved     BOOLEAN NOT NULL DEFAULT FALSE,
    casting_date    DATE,
    CONSTRAINT pk_casting PRIMARY KEY (id_actor, id_project),
    CONSTRAINT fk_casting_actor
        FOREIGN KEY (id_actor) REFERENCES actor (id_actor) ON DELETE CASCADE,
    CONSTRAINT fk_casting_project
        FOREIGN KEY (id_project) REFERENCES project (id_project) ON DELETE CASCADE
);

-- 9. EQUIPMENT_USAGE (capture_session - equipment)
CREATE TABLE equipment_usage (
    id_session      INTEGER NOT NULL,
    id_equipment    INTEGER NOT NULL,
    calibration_notes TEXT,
    CONSTRAINT pk_equipment_usage PRIMARY KEY (id_session, id_equipment),
    CONSTRAINT fk_eu_session
        FOREIGN KEY (id_session) REFERENCES capture_session (id_session) ON DELETE CASCADE,
    CONSTRAINT fk_eu_equipment
        FOREIGN KEY (id_equipment) REFERENCES equipment (id_equipment) ON DELETE CASCADE
);

-- 10. PROJECT_MEMBER (employee ↔ project)
CREATE TABLE project_member (
    id_employee     INTEGER NOT NULL,
    id_project      INTEGER NOT NULL,
    role_in_project VARCHAR(100) NOT NULL,
    assigned_date   DATE NOT NULL DEFAULT CURRENT_DATE,
    CONSTRAINT pk_project_member PRIMARY KEY (id_employee, id_project),
    CONSTRAINT fk_pm_employee
        FOREIGN KEY (id_employee) REFERENCES employee (id_employee) ON DELETE CASCADE,
    CONSTRAINT fk_pm_project
        FOREIGN KEY (id_project) REFERENCES project (id_project) ON DELETE CASCADE
);

-- 11. SESSION_PARTICIPANT (actor ↔ capture_session)
CREATE TABLE session_participant (
    id_session      INTEGER NOT NULL,
    id_actor        INTEGER NOT NULL,
    participation_role VARCHAR(50),
    call_time       TIMESTAMP,
    wrap_time       TIMESTAMP,
    is_present      BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT pk_session_participant PRIMARY KEY (id_session, id_actor),
    CONSTRAINT fk_sp_session
        FOREIGN KEY (id_session) REFERENCES capture_session (id_session) ON DELETE CASCADE,
    CONSTRAINT fk_sp_actor
        FOREIGN KEY (id_actor) REFERENCES actor (id_actor) ON DELETE CASCADE
);
