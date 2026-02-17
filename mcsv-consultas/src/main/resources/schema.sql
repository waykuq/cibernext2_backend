-- Deshabilitar la verificación de claves foráneas temporalmente para evitar errores de orden
SET FOREIGN_KEY_CHECKS = 0;

-- ---------------------------------
-- SECCIÓN 6: COMUNICACIÓN (FORO)
-- ---------------------------------
-- OJO: depende de usuario (AUTH). Se deja usuario_id sin FK.

DROP TABLE IF EXISTS `consulta`;
CREATE TABLE `consulta` (
                            `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                            `titulo` VARCHAR(255),
                            `mensaje` TEXT NOT NULL,
                            `fecha` DATETIME DEFAULT CURRENT_TIMESTAMP,
                            `estado` BOOL DEFAULT 0,
                            `usuario_id` BIGINT NOT NULL COMMENT 'Autor (alumno o profesor).',
                            `registro_alumno_id` BIGINT NULL COMMENT 'Matrícula del alumno que inicia el hilo.',
                            `unidad_aprendizaje_id` BIGINT NOT NULL COMMENT 'Unidad sobre la que se pregunta.',
                            `consulta_padre_id` BIGINT NULL COMMENT 'Mensaje al que responde (NULL si es el inicio).',
                          --  CONSTRAINT `fk_consulta_registro_alumno` FOREIGN KEY (`registro_alumno_id`) REFERENCES `registro_alumno` (`id`) ON DELETE CASCADE,
                          --  CONSTRAINT `fk_consulta_unidad_aprendizaje` FOREIGN KEY (`unidad_aprendizaje_id`) REFERENCES `unidad_aprendizaje` (`id`) ON DELETE CASCADE,
                            CONSTRAINT `fk_consulta_padre` FOREIGN KEY (`consulta_padre_id`) REFERENCES `consulta` (`id`) ON DELETE CASCADE
    -- FK a usuario se omite porque pertenece a AUTH SERVICE:
    -- ,CONSTRAINT `fk_consulta_usuario` FOREIGN KEY (`usuario_id`) REFERENCES `usuario` (`id`) ON DELETE CASCADE
) COMMENT='Sistema de foro/consultas. Auto-referenciado para hilos de respuestas.';



