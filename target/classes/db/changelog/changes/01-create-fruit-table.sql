--liquibase formatted sql

--changeset jules:1
CREATE TABLE fruit (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);
