DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS flowers;
DROP TABLE IF EXISTS garden;

create table flowers (flower_id INT AUTO_INCREMENT PRIMARY KEY, flower_name VARCHAR(255));

create table users (user_id INT AUTO_INCREMENT PRIMARY KEY, user_name VARCHAR(255), flower_id int,
                    CONSTRAINT id_flower FOREIGN KEY(flower_id) REFERENCES flowers(flower_id));

CREATE TABLE garden (user_id INT, flower_id INT,
                     CONSTRAINT pk_garden PRIMARY KEY (user_id, flower_id),
                     CONSTRAINT user_id FOREIGN KEY (user_id) REFERENCES users(user_id),
                     CONSTRAINT flower_id  FOREIGN KEY (flower_id) REFERENCES flowers(flower_id);
);

INSERT INTO flowers  (flower_name)
VALUES ('roza'),
       ('lilia'),
       ('bratki'),
       ('chryzantemy'),
       ('rododendron')