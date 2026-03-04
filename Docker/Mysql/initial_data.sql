DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS flowers;

create table flowers (flower_id INT AUTO_INCREMENT PRIMARY KEY, flower_name VARCHAR(255));

create table users (user_id INT AUTO_INCREMENT PRIMARY KEY, user_name VARCHAR(255), flower_id int,
                    CONSTRAINT id_flower FOREIGN KEY(flower_id) REFERENCES flowers(flower_id));

INSERT INTO flowers  (flower_id, flower_name)
VALUES (0, 'roza'),
       (1, 'lilia'),
       (2, 'bratki'),
       (3, 'chryzantemy'),
       (4, 'rododendron')