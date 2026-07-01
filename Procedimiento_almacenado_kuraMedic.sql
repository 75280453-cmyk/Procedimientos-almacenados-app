
-- =========================================================
-- 1. PACIENTES
-- =========================================================

CREATE PROCEDURE sp_paciente_insertar
    @idpaciente VARCHAR(10),
    @nombre VARCHAR(100),
    @direccion VARCHAR(150),
    @telefono VARCHAR(15),
    @email VARCHAR(100),
    @fecha_nacimiento DATE,
    @tipo_paciente VARCHAR(20)
AS
BEGIN
    INSERT INTO pacientes
    VALUES(@idpaciente, @nombre, @direccion, @telefono, @email, @fecha_nacimiento, @tipo_paciente)
END
GO

CREATE PROCEDURE sp_paciente_actualizar
    @idpaciente VARCHAR(10),
    @nombre VARCHAR(100),
    @direccion VARCHAR(150),
    @telefono VARCHAR(15),
    @email VARCHAR(100),
    @fecha_nacimiento DATE,
    @tipo_paciente VARCHAR(20)
AS
BEGIN
    UPDATE pacientes
    SET nombre = @nombre,
        direccion = @direccion,
        telefono = @telefono,
        email = @email,
        fecha_nacimiento = @fecha_nacimiento,
        tipo_paciente = @tipo_paciente
    WHERE idpaciente = @idpaciente
END
GO

CREATE PROCEDURE sp_paciente_eliminar
    @idpaciente VARCHAR(10)
AS
BEGIN
    DELETE FROM pacientes
    WHERE idpaciente = @idpaciente
END
GO

CREATE PROCEDURE sp_paciente_buscar
    @idpaciente VARCHAR(10)
AS
BEGIN
    SELECT *
    FROM pacientes
    WHERE idpaciente = @idpaciente
END
GO

CREATE PROCEDURE sp_paciente_listar
AS
BEGIN
    SELECT * FROM pacientes
END
GO

CREATE PROCEDURE sp_paciente_buscar_nombre
    @nombre VARCHAR(100)
AS
BEGIN
    SELECT *
    FROM pacientes
    WHERE nombre LIKE @nombre + '%'
END
GO

-- Obtener el idpaciente a partir del nombre exacto
CREATE PROCEDURE sp_paciente_codigo_por_nombre
    @nombre VARCHAR(100)
AS
BEGIN
    SELECT idpaciente
    FROM pacientes
    WHERE nombre = @nombre
END
GO

-- Listar pacientes filtrando por tipo_paciente
CREATE PROCEDURE sp_paciente_listar_por_tipo
    @tipo_paciente VARCHAR(20)
AS
BEGIN
    SELECT *
    FROM pacientes
    WHERE tipo_paciente = @tipo_paciente
    ORDER BY nombre
END
GO


-- =========================================================
-- 2. MEDICOS
-- =========================================================

CREATE PROCEDURE sp_medico_insertar
    @idmedico VARCHAR(10),
    @nombre VARCHAR(100),
    @direccion VARCHAR(150),
    @telefono VARCHAR(15),
    @email VARCHAR(100),
    @cmp VARCHAR(20),
    @idespecialidad VARCHAR(10)
AS
BEGIN
    INSERT INTO medicos
    VALUES(@idmedico, @nombre, @direccion, @telefono, @email, @cmp, @idespecialidad)
END
GO

CREATE PROCEDURE sp_medico_actualizar
    @idmedico VARCHAR(10),
    @nombre VARCHAR(100),
    @direccion VARCHAR(150),
    @telefono VARCHAR(15),
    @email VARCHAR(100),
    @cmp VARCHAR(20),
    @idespecialidad VARCHAR(10)
AS
BEGIN
    UPDATE medicos
    SET nombre = @nombre,
        direccion = @direccion,
        telefono = @telefono,
        email = @email,
        cmp = @cmp,
        idespecialidad = @idespecialidad
    WHERE idmedico = @idmedico
END
GO

CREATE PROCEDURE sp_medico_eliminar
    @idmedico VARCHAR(10)
AS
BEGIN
    DELETE FROM medicos
    WHERE idmedico = @idmedico
END
GO

CREATE PROCEDURE sp_medico_buscar
    @idmedico VARCHAR(10)
AS
BEGIN
    SELECT *
    FROM medicos
    WHERE idmedico = @idmedico
END
GO

CREATE PROCEDURE sp_medico_listar
AS
BEGIN
    SELECT * FROM medicos
END
GO

CREATE PROCEDURE sp_medico_buscar_nombre
    @nombre VARCHAR(100)
AS
BEGIN
    SELECT *
    FROM medicos
    WHERE nombre LIKE @nombre + '%'
END
GO

-- Obtener el idmedico a partir del nombre exacto
CREATE PROCEDURE sp_medico_codigo_por_nombre
    @nombre VARCHAR(100)
AS
BEGIN
    SELECT idmedico
    FROM medicos
    WHERE nombre = @nombre
END
GO

-- Listar médicos filtrando por especialidad
CREATE PROCEDURE sp_medico_listar_por_especialidad
    @idespecialidad VARCHAR(10)
AS
BEGIN
    SELECT *
    FROM medicos
    WHERE idespecialidad = @idespecialidad
    ORDER BY nombre
END
GO


-- =========================================================
-- 3. SEDES
-- =========================================================

CREATE PROCEDURE sp_sede_insertar
    @idsede VARCHAR(10),
    @nombre VARCHAR(100),
    @direccion VARCHAR(150),
    @telefono VARCHAR(15),
    @email VARCHAR(100),
    @distrito VARCHAR(80),
    @ciudad VARCHAR(80)
AS
BEGIN
    INSERT INTO sedes
    VALUES(@idsede, @nombre, @direccion, @telefono, @email, @distrito, @ciudad)
END
GO

CREATE PROCEDURE sp_sede_actualizar
    @idsede VARCHAR(10),
    @nombre VARCHAR(100),
    @direccion VARCHAR(150),
    @telefono VARCHAR(15),
    @email VARCHAR(100),
    @distrito VARCHAR(80),
    @ciudad VARCHAR(80)
AS
BEGIN
    UPDATE sedes
    SET nombre = @nombre,
        direccion = @direccion,
        telefono = @telefono,
        email = @email,
        distrito = @distrito,
        ciudad = @ciudad
    WHERE idsede = @idsede
END
GO

CREATE PROCEDURE sp_sede_eliminar
    @idsede VARCHAR(10)
AS
BEGIN
    DELETE FROM sedes
    WHERE idsede = @idsede
END
GO

CREATE PROCEDURE sp_sede_buscar
    @idsede VARCHAR(10)
AS
BEGIN
    SELECT *
    FROM sedes
    WHERE idsede = @idsede
END
GO

CREATE PROCEDURE sp_sede_listar
AS
BEGIN
    SELECT * FROM sedes
END
GO

CREATE PROCEDURE sp_sede_buscar_nombre
    @nombre VARCHAR(100)
AS
BEGIN
    SELECT *
    FROM sedes
    WHERE nombre LIKE @nombre + '%'
END
GO

-- Obtener el idsede a partir del nombre exacto
CREATE PROCEDURE sp_sede_codigo_por_nombre
    @nombre VARCHAR(100)
AS
BEGIN
    SELECT idsede
    FROM sedes
    WHERE nombre = @nombre
END
GO

-- Listar sedes filtrando por ciudad
CREATE PROCEDURE sp_sede_listar_por_ciudad
    @ciudad VARCHAR(80)
AS
BEGIN
    SELECT *
    FROM sedes
    WHERE ciudad = @ciudad
    ORDER BY nombre
END
GO


-- =========================================================
-- 4. ESPECIALIDADES
-- =========================================================

CREATE PROCEDURE sp_especialidad_insertar
    @idespecialidad VARCHAR(10),
    @nombre VARCHAR(100),
    @descripcion VARCHAR(250),
    @area VARCHAR(80)
AS
BEGIN
    INSERT INTO especialidades
    VALUES(@idespecialidad, @nombre, @descripcion, @area)
END
GO

CREATE PROCEDURE sp_especialidad_actualizar
    @idespecialidad VARCHAR(10),
    @nombre VARCHAR(100),
    @descripcion VARCHAR(250),
    @area VARCHAR(80)
AS
BEGIN
    UPDATE especialidades
    SET nombre = @nombre,
        descripcion = @descripcion,
        area = @area
    WHERE idespecialidad = @idespecialidad
END
GO

CREATE PROCEDURE sp_especialidad_eliminar
    @idespecialidad VARCHAR(10)
AS
BEGIN
    DELETE FROM especialidades
    WHERE idespecialidad = @idespecialidad
END
GO

CREATE PROCEDURE sp_especialidad_buscar
    @idespecialidad VARCHAR(10)
AS
BEGIN
    SELECT *
    FROM especialidades
    WHERE idespecialidad = @idespecialidad
END
GO

CREATE PROCEDURE sp_especialidad_listar
AS
BEGIN
    SELECT * FROM especialidades
END
GO

CREATE PROCEDURE sp_especialidad_buscar_nombre
    @nombre VARCHAR(100)
AS
BEGIN
    SELECT *
    FROM especialidades
    WHERE nombre LIKE @nombre + '%'
END
GO

-- Obtener el idespecialidad a partir del nombre exacto
CREATE PROCEDURE sp_especialidad_codigo_por_nombre
    @nombre VARCHAR(100)
AS
BEGIN
    SELECT idespecialidad
    FROM especialidades
    WHERE nombre = @nombre
END
GO

-- Listar especialidades filtrando por area
CREATE PROCEDURE sp_especialidad_listar_por_area
    @area VARCHAR(80)
AS
BEGIN
    SELECT *
    FROM especialidades
    WHERE area = @area
    ORDER BY nombre
END
GO
GO

-- =========================================================
-- Arreglar INSERTS
-- =========================================================

ALTER PROCEDURE sp_especialidad_insertar
    @idespecialidad VARCHAR(10),
    @nombre VARCHAR(100),
    @descripcion VARCHAR(250),
    @area VARCHAR(80)
AS
BEGIN
    INSERT INTO especialidades (idespecialidad, nombre, descripcion, area)
    VALUES(@idespecialidad, @nombre, @descripcion, @area)
END
GO

ALTER PROCEDURE sp_medico_insertar
    @idmedico VARCHAR(10),
    @nombre VARCHAR(100),
    @direccion VARCHAR(150),
    @telefono VARCHAR(15),
    @email VARCHAR(100),
    @cmp VARCHAR(20),
    @idespecialidad VARCHAR(10)
AS
BEGIN
    INSERT INTO medicos (idmedico, nombre, direccion, telefono, email, cmp, idespecialidad)
    VALUES(@idmedico, @nombre, @direccion, @telefono, @email, @cmp, @idespecialidad)
END
GO

ALTER PROCEDURE sp_paciente_insertar
    @idpaciente VARCHAR(10),
    @nombre VARCHAR(100),
    @direccion VARCHAR(150),
    @telefono VARCHAR(15),
    @email VARCHAR(100),
    @fecha_nacimiento DATE,
    @tipo_paciente VARCHAR(20)
AS
BEGIN
    INSERT INTO pacientes (idpaciente, nombre, direccion, telefono, email, fecha_nacimiento, tipo_paciente)
    VALUES(@idpaciente, @nombre, @direccion, @telefono, @email, @fecha_nacimiento, @tipo_paciente)
END
GO

ALTER PROCEDURE sp_sede_insertar
    @idsede VARCHAR(10),
    @nombre VARCHAR(100),
    @direccion VARCHAR(150),
    @telefono VARCHAR(15),
    @email VARCHAR(100),
    @distrito VARCHAR(80),
    @ciudad VARCHAR(80)
AS
BEGIN
    INSERT INTO sedes (idsede, nombre, direccion, telefono, email, distrito, ciudad)
    VALUES(@idsede, @nombre, @direccion, @telefono, @email, @distrito, @ciudad)
END
GO
