DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS flowers;

create table flowers (flower_id SERIAL PRIMARY key, flower_name varchar);

create table users (user_id SERIAL PRIMARY key, user_name varchar, flower_id int,
                    CONSTRAINT id_flower FOREIGN KEY(flower_id) REFERENCES flowers(flower_id));

INSERT INTO flowers  (flower_id, flower_name)
VALUES (0, 'roza'),
       (1, 'lilia'),
       (2, 'bratki'),
       (3, 'chryzantemy'),
       (4, 'rododendron')