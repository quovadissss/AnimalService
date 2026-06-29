drop table appointment;
drop table animal;
drop table owner;
drop table users;
drop table disease_symptom;
drop table symptom;
drop table recommendation;
drop table disease;
-- Симптомы
CREATE TABLE symptom (
                         symptom_id SERIAL PRIMARY KEY,
                         name VARCHAR(100) NOT NULL UNIQUE
);

-- Болезни
CREATE TABLE disease (
                         disease_id SERIAL PRIMARY KEY,
                         name VARCHAR(150) NOT NULL UNIQUE,
                         severity_level VARCHAR(20) CHECK (severity_level IN ('Low','Moderate','High','Critical'))
);

-- Связь болезнь ↔ симптом (многие-ко-многим)
CREATE TABLE disease_symptom (
                                 disease_id INT REFERENCES disease(disease_id) ON DELETE CASCADE,
                                 symptom_id INT REFERENCES symptom(symptom_id) ON DELETE CASCADE,
                                 PRIMARY KEY (disease_id, symptom_id)
);

-- Рекомендации для болезни
CREATE TABLE recommendation (
                                recommendation_id SERIAL PRIMARY KEY,
                                disease_id INT REFERENCES disease(disease_id)  ON DELETE CASCADE,
                                text TEXT NOT NULL
);

CREATE TABLE users (
                       user_id SERIAL PRIMARY KEY,
                       username VARCHAR(50) UNIQUE NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       role VARCHAR(20) NOT NULL DEFAULT 'USER',
                       is_enabled BOOLEAN NOT NULL DEFAULT TRUE,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE owner (
                       owner_id SERIAL PRIMARY KEY,
                       name VARCHAR(100) NOT NULL,
                       user_id INTEGER UNIQUE NOT NULL,
                       CONSTRAINT fk_owner_user
                           FOREIGN KEY (user_id)
                               REFERENCES users(user_id)
                               ON DELETE CASCADE
);

-- Животное
CREATE TABLE animal (
                        animal_id SERIAL PRIMARY KEY,
                        owner_id INT REFERENCES owner(owner_id) ON DELETE CASCADE,
                        name VARCHAR(100) NOT NULL,
                        species VARCHAR(50),  -- Собака, кошка, корова и т.п.
                        age INT,
                        weight FLOAT
);

-- История приёмов
CREATE TABLE appointment (
                             appointment_id SERIAL PRIMARY KEY,
                             animal_id INT REFERENCES animal(animal_id) ON DELETE CASCADE,
                             date TIMESTAMP DEFAULT NOW(),
                             notes TEXT,
                             diagnosis TEXT
);
