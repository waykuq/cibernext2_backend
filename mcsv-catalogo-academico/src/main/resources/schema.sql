-- Deshabilitar la verificación de claves foráneas temporalmente para evitar errores de orden
SET FOREIGN_KEY_CHECKS = 0;


-- ---------------------------------
-- SECCIÓN 2: ESTRUCTURA ACADÉMICA
-- ---------------------------------

DROP TABLE IF EXISTS `area_especializacion`;
CREATE TABLE `area_especializacion` (
                                        `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                        `nombre` VARCHAR(255) NOT NULL,
                                        `descripcion` TEXT
) COMMENT='Define las áreas de estudio o carreras (e.g., Ingeniería de Software).';

DROP TABLE IF EXISTS `curso`;
CREATE TABLE `curso` (
                         `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                         `codigo` VARCHAR(50) UNIQUE NOT NULL,
                         `nombre` VARCHAR(255) NOT NULL,
                         `descripcion` TEXT
) COMMENT='Define un curso como una entidad única (e.g., CS101 Algoritmos).';

DROP TABLE IF EXISTS `curricula`;
CREATE TABLE `curricula` (
                             `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                             `curso_id` BIGINT NOT NULL,
                             `area_especializacion_id` BIGINT NOT NULL,
                             `descripcion` TEXT COMMENT 'Descripción del curso específica para esta área.',
                             `orden` INT COMMENT 'Orden del curso dentro de la malla curricular del área.',
                             CONSTRAINT `fk_curricula_curso` FOREIGN KEY (`curso_id`) REFERENCES `curso` (`id`) ON DELETE CASCADE,
                             CONSTRAINT `fk_curricula_area` FOREIGN KEY (`area_especializacion_id`) REFERENCES `area_especializacion` (`id`) ON DELETE CASCADE,
                             UNIQUE (`curso_id`, `area_especializacion_id`)
) COMMENT='Tabla de unión que define a qué áreas pertenece un curso y sus atributos específicos en ese contexto.';

DROP TABLE IF EXISTS `unidad_aprendizaje`;
CREATE TABLE `unidad_aprendizaje` (
                                      `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                      `nombre` VARCHAR(255) NOT NULL,
                                      `codigo` VARCHAR(50),
                                      `descripcion` TEXT,
                                      `estado` VARCHAR(50),
                                      `curso_id` BIGINT NOT NULL,
                                      `id_padre` BIGINT NULL COMMENT 'Para estructura jerárquica (tema/subtema).',
                                      `id_anterior` BIGINT NULL COMMENT 'Para estructura secuencial (lección anterior).',
                                      `id_siguiente` BIGINT NULL COMMENT 'Para estructura secuencial (lección siguiente).',
                                      CONSTRAINT `fk_unidad_curso` FOREIGN KEY (`curso_id`) REFERENCES `curso` (`id`) ON DELETE CASCADE,
                                      CONSTRAINT `fk_unidad_padre` FOREIGN KEY (`id_padre`) REFERENCES `unidad_aprendizaje` (`id`) ON DELETE SET NULL,
                                      CONSTRAINT `fk_unidad_anterior` FOREIGN KEY (`id_anterior`) REFERENCES `unidad_aprendizaje` (`id`) ON DELETE SET NULL,
                                      CONSTRAINT `fk_unidad_siguiente` FOREIGN KEY (`id_siguiente`) REFERENCES `unidad_aprendizaje` (`id`) ON DELETE SET NULL,
                                      UNIQUE (`id_anterior`),
                                      UNIQUE (`id_siguiente`)
) COMMENT='Contenido detallado (temas, subtemas) de un curso específico.';


-- ---------------------------------
-- SECCIÓN 3: GESTIÓN DE CONTENIDO
-- ---------------------------------

DROP TABLE IF EXISTS `tipo_documento`;
CREATE TABLE `tipo_documento` (
                                  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                  `nombre` VARCHAR(100) NOT NULL,
                                  `extension` VARCHAR(50)
) COMMENT='Tipos de documentos (e.g., PDF, Video, Enlace).';

DROP TABLE IF EXISTS `documento`;
CREATE TABLE `documento` (
                             `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                             `nombre` VARCHAR(255) NOT NULL,
                             `archivo` VARCHAR(512) NOT NULL COMMENT 'URL o ruta al archivo',
                             `descripcion` TEXT,
                             `tipo_documento_id` BIGINT,
                             `unidad_aprendizaje_id` BIGINT NOT NULL,
                             CONSTRAINT `fk_documento_tipo_documento` FOREIGN KEY (`tipo_documento_id`) REFERENCES `tipo_documento` (`id`) ON DELETE SET NULL,
                             CONSTRAINT `fk_documento_unidad_aprendizaje` FOREIGN KEY (`unidad_aprendizaje_id`) REFERENCES `unidad_aprendizaje` (`id`) ON DELETE CASCADE
) COMMENT='Archivos y recursos asociados a una unidad de aprendizaje.';


-- ---------------------------------
-- SECCIÓN 4: ASOCIACIONES USUARIO-CURSO
-- ---------------------------------
-- OJO: estas tablas dependen de profesor/alumno/usuario que son de AUTH.
-- Si ya no quieres depender de AUTH, se recomienda usar usuario_id (del micro auth)
-- como simple referencia (sin FK), o replicar tablas profesor/alumno en este micro.

DROP TABLE IF EXISTS `curso_profesor`;
CREATE TABLE `curso_profesor` (
                                  `curso_id` BIGINT NOT NULL,
                                  `profesor_usuario_id` BIGINT NOT NULL,
                                  PRIMARY KEY (`curso_id`, `profesor_usuario_id`),
                                  CONSTRAINT `fk_curso_profesor_curso` FOREIGN KEY (`curso_id`) REFERENCES `curso` (`id`) ON DELETE CASCADE
    -- FK a profesor se omite porque pertenece a AUTH SERVICE:
    -- ,CONSTRAINT `fk_curso_profesor_profesor` FOREIGN KEY (`profesor_usuario_id`) REFERENCES `profesor` (`usuario_id`) ON DELETE CASCADE
) COMMENT='Asigna profesores a los cursos.';

DROP TABLE IF EXISTS `registro_alumno`;
CREATE TABLE `registro_alumno` (
                                   `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                   `curso_id` BIGINT NOT NULL,
                                   `alumno_usuario_id` BIGINT NOT NULL,
                                   `profesor_usuario_id` BIGINT NOT NULL,
                                   `fecha_inscripcion` DATETIME DEFAULT CURRENT_TIMESTAMP,
                                   CONSTRAINT `fk_registro_alumno_curso` FOREIGN KEY (`curso_id`) REFERENCES `curso` (`id`) ON DELETE CASCADE,
                                   UNIQUE (`curso_id`, `alumno_usuario_id`)
    -- FKs a alumno/profesor se omiten porque pertenecen a AUTH SERVICE:
    -- ,CONSTRAINT `fk_registro_alumno_alumno` FOREIGN KEY (`alumno_usuario_id`) REFERENCES `alumno` (`usuario_id`) ON DELETE CASCADE
    -- ,CONSTRAINT `fk_registro_alumno_profesor` FOREIGN KEY (`profesor_usuario_id`) REFERENCES `profesor` (`usuario_id`) ON DELETE CASCADE
) COMMENT='Inscripción del alumno y asociación al profesor responsable.';


-- ---------------------------------
-- SECCIÓN 5: SISTEMA DE EVALUACIÓN
-- ---------------------------------

DROP TABLE IF EXISTS `evaluacion`;
CREATE TABLE `evaluacion` (
                              `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                              `descripcion` TEXT,
                              `tiempo` INT COMMENT 'Tiempo límite en minutos.',
                              `unidad_aprendizaje_id` BIGINT UNIQUE COMMENT 'Una evaluación pertenece a una única unidad (1 a 1 opcional).',
                              CONSTRAINT `fk_evaluacion_unidad_aprendizaje` FOREIGN KEY (`unidad_aprendizaje_id`) REFERENCES `unidad_aprendizaje` (`id`) ON DELETE CASCADE
) COMMENT='Define una evaluación o examen.';

DROP TABLE IF EXISTS `tipo_pregunta`;
CREATE TABLE `tipo_pregunta` (
                                 `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                 `nombre` VARCHAR(100) NOT NULL COMMENT 'e.g., Opción Múltiple, Verdadero/Falso, Respuesta Corta',
                                 `descripcion` TEXT
) COMMENT='Categoriza los tipos de preguntas.';

DROP TABLE IF EXISTS `pregunta`;
CREATE TABLE `pregunta` (
                            `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                            `descripcion` TEXT NOT NULL,
                            `evaluacion_id` BIGINT NOT NULL,
                            `tipo_pregunta_id` BIGINT,
                            CONSTRAINT `fk_pregunta_evaluacion` FOREIGN KEY (`evaluacion_id`) REFERENCES `evaluacion` (`id`) ON DELETE CASCADE,
                            CONSTRAINT `fk_pregunta_tipo_pregunta` FOREIGN KEY (`tipo_pregunta_id`) REFERENCES `tipo_pregunta` (`id`) ON DELETE SET NULL
) COMMENT='Almacena las preguntas de una evaluación.';

DROP TABLE IF EXISTS `respuesta`;
CREATE TABLE `respuesta` (
                             `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                             `descripcion` TEXT NOT NULL,
                             `valor` DECIMAL(5,2) DEFAULT 0.00 COMMENT 'Puntaje o 1.0 correcta, 0.0 incorrecta.',
                             `pregunta_id` BIGINT NOT NULL,
                             CONSTRAINT `fk_respuesta_pregunta` FOREIGN KEY (`pregunta_id`) REFERENCES `pregunta` (`id`) ON DELETE CASCADE
) COMMENT='Opciones de respuesta para una pregunta.';

DROP TABLE IF EXISTS `intento`;
CREATE TABLE `intento` (
                           `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                           `numero` INT NOT NULL DEFAULT 1,
                           `fecha` DATETIME DEFAULT CURRENT_TIMESTAMP,
                           `nota` DECIMAL(5,2),
                           `evaluacion_id` BIGINT NOT NULL,
                           `registro_alumno_id` BIGINT NOT NULL,
                           CONSTRAINT `fk_intento_evaluacion` FOREIGN KEY (`evaluacion_id`) REFERENCES `evaluacion` (`id`) ON DELETE CASCADE,
                           CONSTRAINT `fk_intento_registro_alumno` FOREIGN KEY (`registro_alumno_id`) REFERENCES `registro_alumno` (`id`) ON DELETE CASCADE
) COMMENT='Registra un intento de un alumno en una evaluación.';

DROP TABLE IF EXISTS `intento_respuesta`;
CREATE TABLE `intento_respuesta` (
                                     `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                     `intento_id` BIGINT NOT NULL,
                                     `pregunta_id` BIGINT NOT NULL,
                                     `respuesta_id` BIGINT NOT NULL,
                                     CONSTRAINT `fk_intento_respuesta_intento` FOREIGN KEY (`intento_id`) REFERENCES `intento` (`id`) ON DELETE CASCADE,
                                     CONSTRAINT `fk_intento_respuesta_pregunta` FOREIGN KEY (`pregunta_id`) REFERENCES `pregunta` (`id`) ON DELETE CASCADE,
                                     CONSTRAINT `fk_intento_respuesta_respuesta` FOREIGN KEY (`respuesta_id`) REFERENCES `respuesta` (`id`) ON DELETE CASCADE,
                                     UNIQUE (`intento_id`, `pregunta_id`)
) COMMENT='Respuesta seleccionada por un alumno para una pregunta en un intento.';




-- ---------------------------------
-- NUEVA TABLA: Registro de visualización por unidad
-- ---------------------------------

DROP TABLE IF EXISTS `unidad_vista`;
CREATE TABLE `unidad_vista` (
                                `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                `unidad_aprendizaje_id` BIGINT NOT NULL,
                                `registro_alumno_id` BIGINT NOT NULL,
                                `fecha_visualizacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
                                CONSTRAINT `fk_unidad_vista_unidad_aprendizaje` FOREIGN KEY (`unidad_aprendizaje_id`) REFERENCES `unidad_aprendizaje` (`id`) ON DELETE CASCADE,
                                CONSTRAINT `fk_unidad_vista_registro_alumno` FOREIGN KEY (`registro_alumno_id`) REFERENCES `registro_alumno` (`id`) ON DELETE CASCADE,
                                UNIQUE (`unidad_aprendizaje_id`, `registro_alumno_id`)
) COMMENT='Registra que el alumno ha visualizado una unidad específica.';

SET FOREIGN_KEY_CHECKS = 1;
