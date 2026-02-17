-- Deshabilitar la verificación de claves foráneas temporalmente para evitar errores de orden
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS `registro_alumno`;
CREATE TABLE `registro_alumno` (
                                   `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                   `curso_id` BIGINT NOT NULL,
                                   `alumno_usuario_id` BIGINT NOT NULL,
                                   `profesor_usuario_id` BIGINT NOT NULL,
                                   `fecha_inscripcion` DATETIME DEFAULT CURRENT_TIMESTAMP,
                                  -- CONSTRAINT `fk_registro_alumno_curso` FOREIGN KEY (`curso_id`) REFERENCES `curso` (`id`) ON DELETE CASCADE,
                                   UNIQUE (`curso_id`, `alumno_usuario_id`)
    -- FKs a alumno/profesor se omiten porque pertenecen a AUTH SERVICE:
    -- ,CONSTRAINT `fk_registro_alumno_alumno` FOREIGN KEY (`alumno_usuario_id`) REFERENCES `alumno` (`usuario_id`) ON DELETE CASCADE
    -- ,CONSTRAINT `fk_registro_alumno_profesor` FOREIGN KEY (`profesor_usuario_id`) REFERENCES `profesor` (`usuario_id`) ON DELETE CASCADE
) COMMENT='Inscripción del alumno y asociación al profesor responsable.';


SET FOREIGN_KEY_CHECKS = 1;
