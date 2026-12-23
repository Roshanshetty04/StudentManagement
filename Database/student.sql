CREATE DATABASE IF NOT EXISTS studentapp;

USE studentapp;

CREATE TABLE IF NOT EXISTS student (
    sid INT NOT NULL AUTO_INCREMENT,
    sname VARCHAR(45) NOT NULL,
    phone BIGINT NOT NULL,
    email VARCHAR(45) NOT NULL,
    branch VARCHAR(45) NOT NULL,
    location VARCHAR(45) NOT NULL,
    password VARCHAR(45) NOT NULL,
    date DATETIME NOT NULL,
    PRIMARY KEY (sid),
    UNIQUE INDEX phone_UNIQUE (phone ASC),
    UNIQUE INDEX email_UNIQUE (email ASC)
);
