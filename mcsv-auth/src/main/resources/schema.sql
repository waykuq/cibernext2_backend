-- ===============================================================================
-- ESQUEMA DE BASE DE DATOS - AUTH SERVICE
-- ===============================================================================
-- Este esquema contiene únicamente las tablas relacionadas con autenticación
-- y gestión de usuarios para el microservicio de autenticación.
-- ===============================================================================

SET FOREIGN_KEY_CHECKS=0;

-- ---------------------------------
-- TABLA: rol
-- ---------------------------------
DROP TABLE IF EXISTS `rol`;
CREATE TABLE `rol` (
                       `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                       `nombre` VARCHAR(50) UNIQUE NOT NULL COMMENT 'Nombre único del rol (e.g., ADMIN, PROFESOR, ALUMNO)',
                       `descripcion` VARCHAR(255) COMMENT 'Descripción del rol',
                       `activo` BOOLEAN DEFAULT TRUE,
                       `fecha_creacion` DATETIME DEFAULT CURRENT_TIMESTAMP
) COMMENT='Tabla de roles para el sistema de autenticación.';

-- ---------------------------------
-- TABLA: usuario (Tabla Base)
-- ---------------------------------
DROP TABLE IF EXISTS `usuario`;
CREATE TABLE `usuario` (
                           `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                           `nombre` VARCHAR(255) NOT NULL,
                           `apellido` VARCHAR(255) NOT NULL,
                           `dni` VARCHAR(20) UNIQUE,
                           `email` VARCHAR(255) UNIQUE NOT NULL,
                           `password` VARCHAR(255) NOT NULL COMMENT 'Contraseña encriptada con BCrypt',
                           `foto_perfil` VARCHAR(500),
                           `telefono` VARCHAR(20),
                           `activo` BOOLEAN DEFAULT TRUE,
                           `fecha_registro` DATETIME DEFAULT CURRENT_TIMESTAMP,
                           `ultimo_acceso` DATETIME,
                           `estado_cuenta` ENUM('ACTIVO', 'SUSPENDIDO', 'BLOQUEADO', 'PENDIENTE') DEFAULT 'ACTIVO',

    -- Para recuperación de contraseña
                           `reset_token` VARCHAR(100),
                           `reset_token_expiry` DATETIME,

    -- Auditoría
                           `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
                           `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

                           INDEX idx_email (email),
                           INDEX idx_dni (dni),
                           INDEX idx_reset_token (reset_token)
) COMMENT='Tabla base para todos los tipos de usuarios (estrategia JOINED).';

-- ---------------------------------
-- TABLA: usuario_rol (Relación Many-to-Many)
-- ---------------------------------
DROP TABLE IF EXISTS `usuario_rol`;
CREATE TABLE `usuario_rol` (
                               `usuario_id` BIGINT NOT NULL,
                               `rol_id` BIGINT NOT NULL,
                               `fecha_asignacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
                               PRIMARY KEY (`usuario_id`, `rol_id`),
                               CONSTRAINT `fk_usuario_rol_usuario` FOREIGN KEY (`usuario_id`)
                                   REFERENCES `usuario`(`id`) ON DELETE CASCADE,
                               CONSTRAINT `fk_usuario_rol_rol` FOREIGN KEY (`rol_id`)
                                   REFERENCES `rol`(`id`) ON DELETE CASCADE
) COMMENT='Tabla intermedia para relación muchos a muchos entre usuario y rol.';

-- ---------------------------------
-- TABLA: administrador (Especialización)
-- ---------------------------------
DROP TABLE IF EXISTS `administrador`;
CREATE TABLE `administrador` (
                                 `usuario_id` BIGINT PRIMARY KEY,
                                 `nivel_acceso` VARCHAR(50) DEFAULT 'FULL',
                                 `departamento` VARCHAR(100),
                                 CONSTRAINT `fk_admin_usuario` FOREIGN KEY (`usuario_id`)
                                     REFERENCES `usuario` (`id`) ON DELETE CASCADE
) COMMENT='Especialización de usuario para Administradores.';

-- ---------------------------------
-- TABLA: profesor (Especialización)
-- ---------------------------------
DROP TABLE IF EXISTS `profesor`;
CREATE TABLE `profesor` (
                            `usuario_id` BIGINT PRIMARY KEY,
                            `codigo_profesor` VARCHAR(20) UNIQUE NOT NULL,
                            `correo_profesional` VARCHAR(100),
                            `biografia` TEXT,
                            `especialidad` VARCHAR(200),
                            `fecha_contratacion` DATE,
                            `estado` ENUM('ACTIVO', 'INACTIVO', 'LICENCIA') DEFAULT 'ACTIVO',
                            CONSTRAINT `fk_profesor_usuario` FOREIGN KEY (`usuario_id`)
                                REFERENCES `usuario` (`id`) ON DELETE CASCADE
) COMMENT='Especialización de usuario para Profesores.';

-- ---------------------------------
-- TABLA: alumno (Especialización)
-- ---------------------------------
DROP TABLE IF EXISTS `alumno`;
CREATE TABLE `alumno` (
                          `usuario_id` BIGINT PRIMARY KEY,
                          `codigo_alumno` VARCHAR(20) UNIQUE NOT NULL,
                          `correo_personal` VARCHAR(100),
                          `pais` VARCHAR(100),
                          `fecha_nacimiento` DATE,
                          `direccion` VARCHAR(255),
                          `estado` ENUM('ACTIVO', 'EGRESADO', 'RETIRADO') DEFAULT 'ACTIVO',
                          CONSTRAINT `fk_alumno_usuario` FOREIGN KEY (`usuario_id`)
                              REFERENCES `usuario` (`id`) ON DELETE CASCADE
) COMMENT='Especialización de usuario para Alumnos.';

-- ---------------------------------
-- TABLA: sesion (Para tracking de sesiones)
-- ---------------------------------
DROP TABLE IF EXISTS `sesion`;
CREATE TABLE `sesion` (
                          `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                          `usuario_id` BIGINT NOT NULL,
                          `token` VARCHAR(500) NOT NULL,
                          `refresh_token` VARCHAR(500),
                          `ip_address` VARCHAR(45),
                          `user_agent` VARCHAR(500),
                          `fecha_inicio` DATETIME DEFAULT CURRENT_TIMESTAMP,
                          `fecha_expiracion` DATETIME,
                          `fecha_ultimo_uso` DATETIME DEFAULT CURRENT_TIMESTAMP,
                          `activa` BOOLEAN DEFAULT TRUE,

                          INDEX idx_token (token(255)),
                          INDEX idx_usuario (usuario_id),
                          INDEX idx_activa (activa),

                          CONSTRAINT `fk_sesion_usuario` FOREIGN KEY (`usuario_id`)
                              REFERENCES `usuario` (`id`) ON DELETE CASCADE
) COMMENT='Registro de sesiones activas para seguridad y auditoría.';

-- ---------------------------------
-- TABLA: log_autenticacion (Auditoría)
-- ---------------------------------
DROP TABLE IF EXISTS `log_autenticacion`;
CREATE TABLE `log_autenticacion` (
                                     `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                     `usuario_id` BIGINT,
                                     `email` VARCHAR(255) NOT NULL,
                                     `accion` ENUM('LOGIN_EXITOSO', 'LOGIN_FALLIDO', 'LOGOUT', 'CAMBIO_PASSWORD',
                  'RESET_PASSWORD', 'REGISTRO', 'TOKEN_REFRESH') NOT NULL,
                                     `ip_address` VARCHAR(45),
                                     `user_agent` VARCHAR(500),
                                     `detalle` TEXT,
                                     `fecha` DATETIME DEFAULT CURRENT_TIMESTAMP,

                                     INDEX idx_usuario (usuario_id),
                                     INDEX idx_email (email),
                                     INDEX idx_fecha (fecha),
                                     INDEX idx_accion (accion),

                                     CONSTRAINT `fk_log_usuario` FOREIGN KEY (`usuario_id`)
                                         REFERENCES `usuario` (`id`) ON DELETE SET NULL
) COMMENT='Registro de todos los eventos de autenticación para auditoría.';

-- ---------------------------------
-- TABLA: configuracion_sistema
-- ---------------------------------
DROP TABLE IF EXISTS `configuracion_sistema`;
CREATE TABLE `configuracion_sistema` (
                                         `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                         `clave` VARCHAR(100) UNIQUE NOT NULL,
                                         `valor` TEXT,
                                         `tipo` ENUM('STRING', 'NUMBER', 'BOOLEAN', 'JSON') DEFAULT 'STRING',
                                         `descripcion` VARCHAR(500),
                                         `modificable` BOOLEAN DEFAULT TRUE,
                                         `actualizado_por` BIGINT,
                                         `actualizado_en` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

                                         CONSTRAINT `fk_config_usuario` FOREIGN KEY (`actualizado_por`)
                                             REFERENCES `usuario` (`id`) ON DELETE SET NULL
) COMMENT='Configuraciones generales del sistema de autenticación.';

SET FOREIGN_KEY_CHECKS=1;

-- ---------------------------------
-- ÍNDICES ADICIONALES PARA RENDIMIENTO
-- ---------------------------------
CREATE INDEX idx_usuario_estado ON usuario(estado_cuenta, activo);
CREATE INDEX idx_usuario_fecha_registro ON usuario(fecha_registro);
CREATE INDEX idx_sesion_expiracion ON sesion(fecha_expiracion, activa);
CREATE INDEX idx_log_fecha_accion ON log_autenticacion(fecha, accion);