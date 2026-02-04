-- ----------------------------------------------------------------------------
-- Model
-------------------------------------------------------------------------------

DROP TABLE Inscripcion;
DROP TABLE Curso;

CREATE TABLE Curso (curso_id BIGINT NOT NULL AUTO_INCREMENT,
    nombre_curso VARCHAR(128) COLLATE latin1_bin NOT NULL,
    localidad VARCHAR(128) COLLATE latin1_bin NOT NULL,
    fecha_alta DATETIME NOT NULL,
    fecha_comienzo DATETIME NOT NULL,
    max_plazas INT NOT NULL,
    plazas_disponibles INT NOT NULL,
    precio DOUBLE NOT NULL,
    CONSTRAINT CursoPK PRIMARY KEY(curso_id),
    CONSTRAINT validMax_plazas CHECK (max_plazas >= 0),
    CONSTRAINT validPlazas_disponibles CHECK (plazas_disponibles >= 0 AND plazas_disponibles <= max_plazas),
    CONSTRAINT validPrecio CHECK (precio >= 0)) ENGINE = InnoDB;

    -- non fai falta añadir todas as restriccions na base de datos se non q se deben de completar na parte de
    -- logica de negocio para asi os errores teñan un mensaje mais descriptivo de cara ao usuario

CREATE TABLE Inscripcion (inscripcionId BIGINT NOT NULL AUTO_INCREMENT,
    curso_id BIGINT NOT NULL,
    tarjeta_banco VARCHAR(16) NOT NULL,
    email VARCHAR(50) COLLATE latin1_bin NOT NULL,
    fecha_inscripcion DATETIME NOT NULL,
    fecha_cancelar DATETIME,
    CONSTRAINT InscripPK PRIMARY KEY(inscripcionId),
    CONSTRAINT InscripCursoFK FOREIGN KEY(curso_id) REFERENCES Curso(curso_id) ON DELETE CASCADE) ENGINE = InnoDB
