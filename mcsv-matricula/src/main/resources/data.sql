
-- -----------------------------------------------------------
-- 5. INSCRIBIR ALUMNOS EN CURSOS (`registro_alumno`)
-- -----------------------------------------------------------

-- == alumnos enfocados en FRONTEND ==
-- Curso 1 (Dev Web I) -> profesor 19 (Natasha R.)
-- Curso 2 (React) -> profesor 3 (Carlos S.)
-- Curso 3 (Angular) -> profesor 3 (Carlos S.)
INSERT INTO `registro_alumno` (`curso_id`, `alumno_usuario_id`, `profesor_usuario_id`) VALUES
                                                                                          (1, 9, 19), (2, 9, 3),    -- Ana Lopez
                                                                                          (1, 11, 19), (3, 11, 3),   -- Carla Kent
                                                                                          (1, 13, 19), (2, 13, 3), (3, 13, 3), -- Elena Garcia
                                                                                          (1, 15, 19), (2, 15, 3),   -- Gabriela Solis
                                                                                          (1, 17, 19), (3, 17, 3),   -- Irene Adler
                                                                                          (1, 20, 19),              -- Laura Jimenez
                                                                                          (2, 22, 3), (3, 22, 3);    -- Nora Castillo

-- Curso 10 (Algoritmia) -> profesor 6 (Anthony S.)
-- Curso 11 (POO C#) -> profesor 6 (Anthony S.)
-- Curso 12 (Spring Boot) -> profesor 6 (Anthony S.)
-- Curso 15 (Python) -> profesor 6 (Anthony S.)
INSERT INTO `registro_alumno` (`curso_id`, `alumno_usuario_id`, `profesor_usuario_id`) VALUES
                                                                                          (10, 10, 6), (12, 10, 6),  -- Bruno Diaz
                                                                                          (10, 14, 6), (11, 14, 6), (12, 14, 6), -- Fernando Torres
                                                                                          (10, 16, 6), (12, 16, 6),  -- Hugo Sanchez
                                                                                          (12, 18, 6),              -- Javier Mascherano
                                                                                          (11, 21, 6), (12, 21, 6),  -- Marcos Rojo
                                                                                          (10, 23, 6), (11, 23, 6),  -- Oscar Velez
                                                                                          (12, 25, 6), (15, 25, 6);  -- Raul Gonzalez

-- Curso 16 (Android) -> profesor 8 (Steve R.)
-- Curso 17 (Flutter) -> profesor 8 (Steve R.)
-- Curso 18 (iOS) -> profesor 6 (Anthony S.)
INSERT INTO `registro_alumno` (`curso_id`, `alumno_usuario_id`, `profesor_usuario_id`) VALUES
                                                                                          (16, 12, 8), (17, 12, 8),   -- David Perez
                                                                                          (17, 24, 8), (18, 24, 6),   -- Patricia Luna
                                                                                          (16, 26, 8), (17, 26, 8), (18, 26, 6), -- Sofia Vergara
                                                                                          (17, 27, 8),              -- Tomas Rincon
                                                                                          (16, 28, 8),              -- Ursula Corbero
                                                                                          (18, 29, 6);              -- Victor Valdes

-- == alumnos en cursos de otras áreas (menor cantidad) ==
-- Curso 7 (Modelado BD) -> profesor 5 (Ricardo T.)
-- Curso 8 (BD I SQL) -> profesor 5 (Ricardo T.)
-- Curso 6 (SCRUM) -> profesor 19 (Natasha R.)
INSERT INTO `registro_alumno` (`curso_id`, `alumno_usuario_id`, `profesor_usuario_id`) VALUES
                                                                                          (7, 9, 5),   -- Ana Lopez
                                                                                          (8, 10, 5),  -- Bruno Diaz
                                                                                          (6, 14, 19); -- Fernando Torres







