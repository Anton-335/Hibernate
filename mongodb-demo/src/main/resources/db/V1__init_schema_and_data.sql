CREATE TABLE IF NOT EXISTS persons (
    name VARCHAR(255) NOT NULL,
    surname VARCHAR(255) NOT NULL,
    age INT NOT NULL,
    phone_number VARCHAR(50),
    city_of_living VARCHAR(255),
    PRIMARY KEY (name, surname, age)
);


INSERT INTO persons (name, surname, age, phone_number, city_of_living) VALUES
('Ivan', 'Ivanov', 25, '111-22-33', 'MOSCOW'),
('Petr', 'Petrov', 30, '444-55-66', 'MOSCOW'),
('Anna', 'Sidorova', 28, '777-88-99', 'SPB'),
('Olga', 'Smirnova', 20, '123-45-67', 'MOSCOW'),
('Ivan', 'Ivanov', 35, '999-00-11', 'SPB'),
('Dmitry', 'Medvedev', 22, '555-66-77', 'KAZAN');