DROP TABLE IF EXISTS enrollment;
DROP TABLE IF EXISTS user_role_mapping;
DROP TABLE IF EXISTS app_user;
DROP TABLE IF EXISTS course;
DROP TABLE IF EXISTS user_role;

CREATE TABLE app_user (
    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    mobile VARCHAR(10) NOT NULL UNIQUE
);

CREATE TABLE course (
    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE user_role (
    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

INSERT INTO user_role(name) VALUES ('staff'), ('student');

CREATE TABLE enrollment (
    app_user_id INT NOT NULL REFERENCES app_user(id) ON DELETE CASCADE,
    course_id INT NOT NULL REFERENCES course(id) ON DELETE CASCADE,
    PRIMARY KEY (app_user_id, course_id)
);

CREATE TABLE user_role_mapping (
    app_user_id INT NOT NULL REFERENCES app_user(id) ON DELETE CASCADE,
    user_role_id INT NOT NULL REFERENCES user_role(id) ON DELETE CASCADE,
    PRIMARY KEY (app_user_id, user_role_id)
);