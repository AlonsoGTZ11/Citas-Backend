-- Crear la tabla Specialty
CREATE TABLE IF NOT EXISTS Specialty (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    consultation_duration INTEGER -- Duración en minutos (opcional)
);

-- Insertar datos iniciales en Specialty
INSERT INTO Specialty (name, consultation_duration) VALUES
('Cardiology', 30),
('Dermatology', 20),
('Pediatrics', 25),
('Neurology', 40),
('Psychiatry', 60),
('Ophthalmology', 30),
('Orthopedics', 30),
('Gynecology', 25),
('General Medicine', 15),
('Endocrinology', 30)
ON CONFLICT DO NOTHING; -- Evita duplicados si ya existen

-- Crear la tabla ConsultingRoom
CREATE TABLE IF NOT EXISTS ConsultingRoom (
    id SERIAL PRIMARY KEY,
    room_number VARCHAR(10) NOT NULL UNIQUE,
    location TEXT
);

-- Insertar datos iniciales en ConsultingRoom
INSERT INTO ConsultingRoom (room_number, location) VALUES
('101', 'Edificio A, Piso 1'),
('102', 'Edificio A, Piso 1'),
('201', 'Edificio B, Piso 2'),
('202', 'Edificio B, Piso 2'),
('301', 'Edificio C, Piso 3')
ON CONFLICT DO NOTHING; -- Evita duplicados si ya existen

-- Crear la tabla Doctor
CREATE TABLE IF NOT EXISTS Doctor (
    id SERIAL PRIMARY KEY,                           -- Corresponde al atributo id en la clase
    full_name VARCHAR(100) NOT NULL,                -- Corresponde a fullName en la clase
    identification_number VARCHAR(50) UNIQUE,      -- Corresponde a identificationNumber en la clase
    collegiate_number VARCHAR(50) UNIQUE,          -- Corresponde a collegiateNumber en la clase
    consultation_address TEXT,                     -- Corresponde a consultationAddress en la clase
    contact_phone VARCHAR(20),                     -- Corresponde a contactPhone en la clase
    contact_email VARCHAR(100) UNIQUE,   -- Corresponde a contactEmail en la clase
    password VARCHAR(20),
    specialty_id INTEGER REFERENCES Specialty(id) ON DELETE SET NULL -- Relación con Specialty
);

-- Crear la tabla Student
CREATE TABLE IF NOT EXISTS Student (
    id SERIAL PRIMARY KEY,                   -- Identificador único del estudiante
    full_name VARCHAR(150) NOT NULL,         -- Nombre completo del estudiante
    student_id VARCHAR(50) UNIQUE NOT NULL,  -- Identificación única del estudiante
    email VARCHAR(100) UNIQUE NOT NULL,      -- Correo electrónico único del estudiante
    password VARCHAR(20),
    phone_number VARCHAR(20)                 -- Número de teléfono del estudiante
);

-- Crear la tabla Appointment
CREATE TABLE IF NOT EXISTS Appointment (
    id SERIAL PRIMARY KEY,                  -- Identificador único de la cita
    student_id VARCHAR(50) NOT NULL,        -- Relación con Student (campo `student_id`)
    doctor_id BIGINT NOT NULL,              -- Relación con Doctor (campo `id`)
    reason TEXT,                            -- Razón de la cita
    date_time TIMESTAMP NOT NULL,           -- Fecha y hora de la cita
    consulting_room_id BIGINT,              -- Relación con ConsultingRoom (campo `id`)
    CONSTRAINT fk_student FOREIGN KEY (student_id) REFERENCES Student(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_doctor FOREIGN KEY (doctor_id) REFERENCES Doctor(id) ON DELETE CASCADE,
    CONSTRAINT fk_consulting_room FOREIGN KEY (consulting_room_id) REFERENCES ConsultingRoom(id) ON DELETE SET NULL
);


-- Crear la tabla Schedule
CREATE TABLE IF NOT EXISTS Schedule (
    id SERIAL PRIMARY KEY,
    doctor_id BIGINT NOT NULL REFERENCES Doctor(id) ON DELETE CASCADE, -- Relación con Doctor
    day_of_week VARCHAR(20) NOT NULL CHECK (day_of_week IN
        ('Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday', 'Sunday')), -- Día de la semana
    start_time TIME NOT NULL,                     -- Hora de inicio del horario
    end_time TIME NOT NULL,                       -- Hora de fin del horario
    CHECK (start_time < end_time)                 -- Validación: el inicio debe ser antes que el fin
);
