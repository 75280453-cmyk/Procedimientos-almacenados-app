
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

-- =========================================================
-- 5. BAJA LOGICA (estado + fecha) - agregar a las 4 tablas
-- =========================================================
-- Ejecutar esta seccion UNA sola vez. Agrega:
--   estado         -> 'ACTIVO' / 'INACTIVO'
--   fecha_registro -> fecha de alta (se llena sola al insertar)
--   fecha_baja     -> fecha en que se dio de baja (NULL si sigue activo)

ALTER TABLE especialidades ADD
    estado          VARCHAR(10)  NOT NULL DEFAULT 'ACTIVO',
    fecha_registro  DATETIME     NOT NULL DEFAULT GETDATE(),
    fecha_baja      DATETIME     NULL;
GO

ALTER TABLE medicos ADD
    estado          VARCHAR(10)  NOT NULL DEFAULT 'ACTIVO',
    fecha_registro  DATETIME     NOT NULL DEFAULT GETDATE(),
    fecha_baja      DATETIME     NULL;
GO

ALTER TABLE pacientes ADD
    estado          VARCHAR(10)  NOT NULL DEFAULT 'ACTIVO',
    fecha_registro  DATETIME     NOT NULL DEFAULT GETDATE(),
    fecha_baja      DATETIME     NULL;
GO

ALTER TABLE sedes ADD
    estado          VARCHAR(10)  NOT NULL DEFAULT 'ACTIVO',
    fecha_registro  DATETIME     NOT NULL DEFAULT GETDATE(),
    fecha_baja      DATETIME     NULL;
GO


-- =========================================================
-- 5.1 ESPECIALIDADES - baja logica y filtros
-- =========================================================

-- Dar de baja (ej: especialidad que la clinica dejo de ofrecer)
CREATE PROCEDURE sp_especialidad_dar_baja
    @idespecialidad VARCHAR(10)
AS
BEGIN
    UPDATE especialidades
    SET estado = 'INACTIVO', fecha_baja = GETDATE()
    WHERE idespecialidad = @idespecialidad
END
GO

-- Reactivar (por si se vuelve a ofrecer)
CREATE PROCEDURE sp_especialidad_reactivar
    @idespecialidad VARCHAR(10)
AS
BEGIN
    UPDATE especialidades
    SET estado = 'ACTIVO', fecha_baja = NULL
    WHERE idespecialidad = @idespecialidad
END
GO

CREATE PROCEDURE sp_especialidad_listar_por_estado
    @estado VARCHAR(10)
AS
BEGIN
    SELECT * FROM especialidades WHERE estado = @estado ORDER BY nombre
END
GO

-- Especialidades registradas en un rango de fechas
CREATE PROCEDURE sp_especialidad_listar_por_fecha
    @desde DATETIME,
    @hasta DATETIME
AS
BEGIN
    SELECT * FROM especialidades
    WHERE fecha_registro BETWEEN @desde AND @hasta
    ORDER BY fecha_registro DESC
END
GO


-- =========================================================
-- 5.2 MEDICOS - baja logica y filtros
-- =========================================================

-- Dar de baja (despedir)
CREATE PROCEDURE sp_medico_dar_baja
    @idmedico VARCHAR(10)
AS
BEGIN
    UPDATE medicos
    SET estado = 'INACTIVO', fecha_baja = GETDATE()
    WHERE idmedico = @idmedico
END
GO

-- Reactivar (recontratar)
CREATE PROCEDURE sp_medico_reactivar
    @idmedico VARCHAR(10)
AS
BEGIN
    UPDATE medicos
    SET estado = 'ACTIVO', fecha_baja = NULL
    WHERE idmedico = @idmedico
END
GO

CREATE PROCEDURE sp_medico_listar_por_estado
    @estado VARCHAR(10)
AS
BEGIN
    SELECT * FROM medicos WHERE estado = @estado ORDER BY nombre
END
GO

-- Medicos contratados en un rango de fechas
CREATE PROCEDURE sp_medico_listar_por_fecha
    @desde DATETIME,
    @hasta DATETIME
AS
BEGIN
    SELECT * FROM medicos
    WHERE fecha_registro BETWEEN @desde AND @hasta
    ORDER BY fecha_registro DESC
END
GO


-- =========================================================
-- 5.3 PACIENTES - baja logica y filtros
-- =========================================================

-- Dar de baja (ej: paciente que ya no atiende la clinica)
CREATE PROCEDURE sp_paciente_dar_baja
    @idpaciente VARCHAR(10)
AS
BEGIN
    UPDATE pacientes
    SET estado = 'INACTIVO', fecha_baja = GETDATE()
    WHERE idpaciente = @idpaciente
END
GO

CREATE PROCEDURE sp_paciente_reactivar
    @idpaciente VARCHAR(10)
AS
BEGIN
    UPDATE pacientes
    SET estado = 'ACTIVO', fecha_baja = NULL
    WHERE idpaciente = @idpaciente
END
GO

CREATE PROCEDURE sp_paciente_listar_por_estado
    @estado VARCHAR(10)
AS
BEGIN
    SELECT * FROM pacientes WHERE estado = @estado ORDER BY nombre
END
GO

-- Pacientes dados de alta en un rango de fechas
CREATE PROCEDURE sp_paciente_listar_por_fecha
    @desde DATETIME,
    @hasta DATETIME
AS
BEGIN
    SELECT * FROM pacientes
    WHERE fecha_registro BETWEEN @desde AND @hasta
    ORDER BY fecha_registro DESC
END
GO


-- =========================================================
-- 5.4 SEDES - baja logica y filtros
-- =========================================================

-- Dar de baja (cerrada / bancarrota)
CREATE PROCEDURE sp_sede_dar_baja
    @idsede VARCHAR(10)
AS
BEGIN
    UPDATE sedes
    SET estado = 'INACTIVO', fecha_baja = GETDATE()
    WHERE idsede = @idsede
END
GO

-- Reactivar (reapertura)
CREATE PROCEDURE sp_sede_reactivar
    @idsede VARCHAR(10)
AS
BEGIN
    UPDATE sedes
    SET estado = 'ACTIVO', fecha_baja = NULL
    WHERE idsede = @idsede
END
GO

CREATE PROCEDURE sp_sede_listar_por_estado
    @estado VARCHAR(10)
AS
BEGIN
    SELECT * FROM sedes WHERE estado = @estado ORDER BY nombre
END
GO

-- Sedes abiertas en un rango de fechas
CREATE PROCEDURE sp_sede_listar_por_fecha
    @desde DATETIME,
    @hasta DATETIME
AS
BEGIN
    SELECT * FROM sedes
    WHERE fecha_registro BETWEEN @desde AND @hasta
    ORDER BY fecha_registro DESC
END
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
