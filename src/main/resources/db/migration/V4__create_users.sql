CREATE TABLE users (
                       sub VARCHAR(255) PRIMARY KEY,
                       user_id VARCHAR(255) UNIQUE,
                       user_name VARCHAR(255),
                       e_mail VARCHAR(255) UNIQUE
);
