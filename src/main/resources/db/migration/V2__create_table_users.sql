CREATE TABLE users (
    id BINARY(16) PRIMARY KEY,
    username varchar(255) NOT NULL UNIQUE,
    password varchar(255) NOT NULL,
    role varchar (255) NOT NULL
);