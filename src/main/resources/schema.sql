CREATE TABLE IF NOT EXISTS alquiler (
    id          SERIAL PRIMARY KEY,
    cliente_id  INTEGER      NOT NULL,
    dias        VARCHAR(9)   NOT NULL,
    fechainicio DATE         NOT NULL,
    status      VARCHAR(1)   DEFAULT 'A'
);
