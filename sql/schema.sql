-- Crear la base de datos
CREATE DATABASE atenciones_db;
GO

-- Usar la base de datos
USE atenciones_db;
GO

-- Crear la tabla atencion
CREATE TABLE atencion (
    id INT IDENTITY(1,1) PRIMARY KEY,
    nombre_paciente VARCHAR(100) NOT NULL,
    apellido_paciente VARCHAR(100) NOT NULL,
    nombre_medico VARCHAR(100) NOT NULL,
    apellido_medico VARCHAR(100) NOT NULL,
    fecha_atencion DATE NOT NULL,
    referencia VARCHAR(255) NULL
);
GO

-- Crear índices para optimizar búsquedas
CREATE INDEX idx_paciente ON atencion(nombre_paciente, apellido_paciente);
CREATE INDEX idx_fecha ON atencion(fecha_atencion);
GO
