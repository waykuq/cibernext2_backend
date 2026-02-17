-- ===============================================================================
-- DATOS INICIALES - AUTH SERVICE
-- ===============================================================================
-- Este script inserta datos iniciales necesarios para el funcionamiento
-- del microservicio de autenticación.
-- ===============================================================================

-- ---------------------------------
-- 1. INSERTAR ROLES DEL SISTEMA
-- ---------------------------------
INSERT INTO `rol` (`id`, `nombre`, `descripcion`, `activo`) VALUES
                                                                (1, 'ADMIN', 'Administrador del sistema con acceso completo', TRUE),
                                                                (2, 'PROFESOR', 'Profesor con acceso a gestión de cursos y alumnos', TRUE),
                                                                (3, 'ALUMNO', 'Alumno con acceso a cursos inscritos', TRUE);

-- ---------------------------------
-- 2. CONTRASEÑA HASHEADA PARA PRUEBAS
-- ---------------------------------
-- Contraseña: contra1234
-- Hash BCrypt generado con factor 12
SET @hashed_password = '$2a$12$AyI5rl14aAMfmRsqL/GhrexfLuHPsz51OHMn4NAJd4rZFTIDpfFO.';

-- ---------------------------------
-- 3. INSERTAR ADMINISTRADORES
-- ---------------------------------
INSERT INTO `usuario` (`id`, `nombre`, `apellido`, `dni`, `email`, `password`,
                       `foto_perfil`, `activo`, `estado_cuenta`, `fecha_registro`) VALUES
                                                                                       (1, 'Admin', 'General', '00000001', 'admin@sistema.com', @hashed_password,
                                                                                        'http://localhost:8082/imagenes/admin.png', TRUE, 'ACTIVO', NOW()),
                                                                                       (2, 'Coordinador', 'Academico', '00000002', 'coordinador@sistema.com', @hashed_password,
                                                                                        'http://localhost:8082/imagenes/admin.png', TRUE, 'ACTIVO', NOW());

-- Especialización en tabla administrador
INSERT INTO `administrador` (`usuario_id`, `nivel_acceso`, `departamento`) VALUES
                                                                               (1, 'FULL', 'Sistemas'),
                                                                               (2, 'FULL', 'Académico');

-- Asignar rol ADMIN
INSERT INTO `usuario_rol` (`usuario_id`, `rol_id`) VALUES
                                                       (1, 1),
                                                       (2, 1);

-- ---------------------------------
-- 4. INSERTAR PROFESORES
-- ---------------------------------
INSERT INTO `usuario` (`id`, `nombre`, `apellido`, `dni`, `email`, `password`,
                       `foto_perfil`, `telefono`, `activo`, `estado_cuenta`) VALUES
                                                                                 (3, 'Carlos', 'Santana', '10000001', 'c.santana@profesor.com', @hashed_password,
                                                                                  'http://localhost:8082/imagenes/profesor.png', '987654321', TRUE, 'ACTIVO'),
                                                                                 (4, 'Diana', 'Prince', '10000002', 'd.prince@profesor.com', @hashed_password,
                                                                                  'http://localhost:8082/imagenes/profesor.png', '990001133', TRUE, 'ACTIVO'),
                                                                                 (5, 'Ricardo', 'Tapia', '10000003', 'r.tapia@profesor.com', @hashed_password,
                                                                                  'http://localhost:8082/imagenes/profesor.png', '985551134', TRUE, 'ACTIVO'),
                                                                                 (6, 'Anthony', 'Stark', '10000004', 'a.stark@profesor.com', @hashed_password,
                                                                                  'http://localhost:8082/imagenes/profesor.png', '972221135', TRUE, 'ACTIVO'),
                                                                                 (7, 'Barbara', 'Gordon', '10000005', 'b.gordon@profesor.com', @hashed_password,
                                                                                  'http://localhost:8082/imagenes/profesor.png', '968881136', TRUE, 'ACTIVO'),
                                                                                 (8, 'Steve', 'Rogers', '10000006', 's.rogers@profesor.com', @hashed_password,
                                                                                  'http://localhost:8082/imagenes/profesor.png', '954441137', TRUE, 'ACTIVO'),
                                                                                 (19, 'Natasha', 'Romanoff', '10000007', 'n.romanoff@profesor.com', @hashed_password,
                                                                                  'http://localhost:8082/imagenes/profesor.png', '937771137', TRUE, 'ACTIVO');

-- Especialización en tabla profesor
INSERT INTO `profesor` (`usuario_id`, `codigo_profesor`, `correo_profesional`, `biografia`,
                        `especialidad`, `fecha_contratacion`, `estado`) VALUES
                                                                            (3, 'PROF-0001', 'csantana@academia.com', 'Especialista en Java y frameworks modernos.',
                                                                             'Backend Development', '2020-01-15', 'ACTIVO'),
                                                                            (4, 'PROF-0002', 'dprince@academia.com', 'Ingeniera de software con experiencia en gestión ágil.',
                                                                             'Project Management', '2019-03-20', 'ACTIVO'),
                                                                            (5, 'PROF-0003', 'rtapia@academia.com', 'Amante de las bases de datos relacionales y NoSQL.',
                                                                             'Database Architecture', '2021-06-10', 'ACTIVO'),
                                                                            (6, 'PROF-0004', 'astark@academia.com', 'Arquitecto de software y evangelista de Spring Boot.',
                                                                             'Software Architecture', '2018-09-01', 'ACTIVO'),
                                                                            (7, 'PROF-0005', 'bgordon@academia.com', 'Profesora enfocada en desarrollo web full stack.',
                                                                             'Full Stack Development', '2020-11-05', 'ACTIVO'),
                                                                            (8, 'PROF-0006', 'srogers@academia.com', 'Desarrollador mobile y docente motivacional.',
                                                                             'Mobile Development', '2019-07-15', 'ACTIVO'),
                                                                            (19, 'PROF-0007', 'nromanoff@academia.com', 'Docente de tecnologías frontend y accesibilidad.',
                                                                             'Frontend Development', '2021-02-20', 'ACTIVO');

-- Asignar rol PROFESOR
INSERT INTO `usuario_rol` (`usuario_id`, `rol_id`) VALUES
                                                       (3, 2), (4, 2), (5, 2), (6, 2), (7, 2), (8, 2), (19, 2);

-- ---------------------------------
-- 5. INSERTAR ALUMNOS
-- ---------------------------------
INSERT INTO `usuario` (`id`, `nombre`, `apellido`, `dni`, `email`, `password`,
                       `foto_perfil`, `activo`, `estado_cuenta`) VALUES
                                                                     (9, 'Ana', 'Lopez', '20000001', 'ana.lopez@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (10, 'Bruno', 'Diaz', '20000002', 'bruno.diaz@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (11, 'Carla', 'Kent', '20000003', 'carla.kent@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (12, 'David', 'Perez', '20000004', 'david.perez@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (13, 'Elena', 'Garcia', '20000005', 'elena.garcia@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (14, 'Fernando', 'Torres', '20000006', 'fernando.t@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (15, 'Gabriela', 'Solis', '20000007', 'gabi.solis@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (16, 'Hugo', 'Sanchez', '20000008', 'hugo.sanchez@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (17, 'Irene', 'Adler', '20000009', 'irene.adler@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (18, 'Javier', 'Mascherano', '20000010', 'j.mascherano@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (20, 'Laura', 'Jimenez', '20000011', 'laura.j@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (21, 'Marcos', 'Rojo', '20000012', 'marcos.r@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (22, 'Nora', 'Castillo', '20000013', 'nora.c@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (23, 'Oscar', 'Velez', '20000014', 'oscar.v@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (24, 'Patricia', 'Luna', '20000015', 'patricia.l@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (25, 'Raul', 'Gonzalez', '20000016', 'raul.g@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (26, 'Sofia', 'Vergara', '20000017', 'sofia.v@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (27, 'Tomas', 'Rincon', '20000018', 'tomas.r@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (28, 'Ursula', 'Corbero', '20000019', 'ursula.c@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO'),
                                                                     (29, 'Victor', 'Valdes', '20000020', 'victor.v@alumno.com', @hashed_password,
                                                                      'http://localhost:8082/imagenes/alumno.png', TRUE, 'ACTIVO');

-- Especialización en tabla alumno
INSERT INTO `alumno` (`usuario_id`, `codigo_alumno`, `correo_personal`, `pais`,
                      `fecha_nacimiento`, `estado`) VALUES
                                                        (9, 'ALU-0001', 'ana.lopez@gmail.com', 'Perú', '2000-05-15', 'ACTIVO'),
                                                        (10, 'ALU-0002', 'bruno.diaz@gmail.com', 'Argentina', '1999-08-20', 'ACTIVO'),
                                                        (11, 'ALU-0003', 'carla.kent@gmail.com', 'México', '2001-03-10', 'ACTIVO'),
                                                        (12, 'ALU-0004', 'david.perez@gmail.com', 'Colombia', '2000-11-25', 'ACTIVO'),
                                                        (13, 'ALU-0005', 'elena.garcia@gmail.com', 'Perú', '1999-12-05', 'ACTIVO'),
                                                        (14, 'ALU-0006', 'fernando.torres@gmail.com', 'Chile', '2001-01-30', 'ACTIVO'),
                                                        (15, 'ALU-0007', 'gabriela.solis@gmail.com', 'Perú', '2000-07-18', 'ACTIVO'),
                                                        (16, 'ALU-0008', 'hugo.sanchez@gmail.com', 'México', '1999-09-22', 'ACTIVO'),
                                                        (17, 'ALU-0009', 'irene.adler@gmail.com', 'Ecuador', '2001-04-12', 'ACTIVO'),
                                                        (18, 'ALU-0010', 'javier.mascherano@gmail.com', 'Argentina', '2000-06-08', 'ACTIVO'),
                                                        (20, 'ALU-0011', 'laura.jimenez@gmail.com', 'Perú', '1999-10-15', 'ACTIVO'),
                                                        (21, 'ALU-0012', 'marcos.rojo@gmail.com', 'Argentina', '2000-02-28', 'ACTIVO'),
                                                        (22, 'ALU-0013', 'nora.castillo@gmail.com', 'Colombia', '2001-05-20', 'ACTIVO'),
                                                        (23, 'ALU-0014', 'oscar.velez@gmail.com', 'Perú', '1999-11-03', 'ACTIVO'),
                                                        (24, 'ALU-0015', 'patricia.luna@gmail.com', 'Chile', '2000-08-14', 'ACTIVO'),
                                                        (25, 'ALU-0016', 'raul.gonzalez@gmail.com', 'México', '2001-07-25', 'ACTIVO'),
                                                        (26, 'ALU-0017', 'sofia.vergara@gmail.com', 'Colombia', '1999-04-17', 'ACTIVO'),
                                                        (27, 'ALU-0018', 'tomas.rincon@gmail.com', 'Venezuela', '2000-09-09', 'ACTIVO'),
                                                        (28, 'ALU-0019', 'ursula.corbero@gmail.com', 'España', '2001-06-30', 'ACTIVO'),
                                                        (29, 'ALU-0020', 'victor.valdes@gmail.com', 'España', '2000-03-22', 'ACTIVO');

-- Asignar rol ALUMNO
INSERT INTO `usuario_rol` (`usuario_id`, `rol_id`) VALUES
                                                       (9, 3), (10, 3), (11, 3), (12, 3), (13, 3), (14, 3), (15, 3), (16, 3), (17, 3),
                                                       (18, 3), (20, 3), (21, 3), (22, 3), (23, 3), (24, 3), (25, 3), (26, 3), (27, 3),
                                                       (28, 3), (29, 3);

-- ---------------------------------
-- 6. CONFIGURACIONES DEL SISTEMA
-- ---------------------------------
INSERT INTO `configuracion_sistema` (`clave`, `valor`, `tipo`, `descripcion`, `modificable`) VALUES
                                                                                                 ('jwt.expiration', '3600000', 'NUMBER', 'Tiempo de expiración del JWT en milisegundos (1 hora)', TRUE),
                                                                                                 ('jwt.refresh-expiration', '86400000', 'NUMBER', 'Tiempo de expiración del refresh token (24 horas)', TRUE),
                                                                                                 ('max.login.attempts', '5', 'NUMBER', 'Número máximo de intentos de login antes de bloquear', TRUE),
                                                                                                 ('password.min.length', '8', 'NUMBER', 'Longitud mínima de contraseña', TRUE),
                                                                                                 ('session.timeout', '1800', 'NUMBER', 'Tiempo de inactividad antes de cerrar sesión (segundos)', TRUE),
                                                                                                 ('email.verificacion.required', 'false', 'BOOLEAN', 'Si se requiere verificación de email al registrarse', TRUE),
                                                                                                 ('two.factor.enabled', 'false', 'BOOLEAN', 'Si está habilitada la autenticación de dos factores', TRUE);

-- ---------------------------------
-- 7. LOG INICIAL DE AUDITORÍA
-- ---------------------------------
INSERT INTO `log_autenticacion` (`usuario_id`, `email`, `accion`, `detalle`) VALUES
                                                                                 (1, 'admin@sistema.com', 'REGISTRO', 'Usuario administrador creado en la inicialización del sistema'),
                                                                                 (2, 'coordinador@sistema.com', 'REGISTRO', 'Usuario coordinador creado en la inicialización del sistema');

-- ---------------------------------
-- 8. INFORMACIÓN ÚTIL
-- ---------------------------------
-- Usuario de prueba para testing:
-- Email: admin@sistema.com
-- Password: contra1234
-- Rol: ADMIN

-- Email: c.santana@profesor.com
-- Password: contra1234
-- Rol: PROFESOR

-- Email: ana.lopez@alumno.com
-- Password: contra1234
-- Rol: ALUMNO



UPDATE usuario
set foto_perfil = 'http://localhost:8080/imagenes/admin.png'
where email like '%sistema.com';

UPDATE usuario
set foto_perfil = 'http://localhost:8080/imagenes/profesor.png'
where email like '%profesor.com';

UPDATE usuario
set foto_perfil = 'http://localhost:8080/imagenes/alumno.png'
where email like '%alumno.com';
