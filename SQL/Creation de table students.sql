CREATE TABLE students (
    id      SERIAL PRIMARY KEY,
    name    VARCHAR(60)       NOT NULL,
    section VARCHAR(20)       NOT NULL,
    grade   DOUBLE PRECISION  NOT NULL
);