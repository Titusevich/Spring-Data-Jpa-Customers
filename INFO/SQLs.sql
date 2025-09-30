
CREATE DATABASE f1rst_db;

CREATE TABLE IF NOT EXISTS customers
  ( id BIGINT NOT NULL AUTO_INCREMENT,
    first_name VARCHAR(200) NOT NULL,
    last_name VARCHAR(200) NOT NULL,
    location VARCHAR(240) NOT NULL,
    nick_instagram VARCHAR(128),
    phone VARCHAR(128) NOT NULL,
    PRIMARY KEY (id)
  );


