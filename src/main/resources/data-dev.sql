DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS users;

CREATE TABLE users (id BIGSERIAL PRIMARY KEY, username VARCHAR(255) UNIQUE);

CREATE TABLE products (id BIGSERIAL PRIMARY KEY,
                       acc_num VARCHAR(255) UNIQUE,
                       balance DOUBLE PRECISION,
                       product_type VARCHAR(255),
                       user_id BIGINT REFERENCES users(id)
);

INSERT INTO users (username) VALUES('Maksimov');
INSERT INTO users (username) VALUES('Afanasev');
INSERT INTO users (username) VALUES('Krendelev');

INSERT INTO products (acc_num, balance, product_type, user_id)
       VALUES('40502', 77000.0, 'ACC', (SELECT id FROM users WHERE username = 'Maksimov'));

INSERT INTO products (acc_num, balance, product_type, user_id)
       VALUES('45503', 270000.0, 'CARD', (SELECT id FROM users WHERE username = 'Afanasev'));

INSERT INTO products (acc_num, balance, product_type, user_id)
       VALUES('40817', 500.0, 'ACC', (SELECT id FROM users WHERE username = 'Krendelev'));