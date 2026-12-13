-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 13-12-2026 a las 03:39:00
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

CREATE DATABASE IF NOT EXISTS Database_prestamos_herramientas DEFAULT CHARACTER SET utf8mb4;
USE Database_prestamos_herramientas;

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `prestamos_herramientas`
--
CREATE DATABASE IF NOT EXISTS `prestamos_herramientas` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `prestamos_herramientas`;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `clientes`
--

DROP TABLE IF EXISTS `clientes`;
CREATE TABLE `clientes` (
  `id` int(11) NOT NULL,
  `apellido` varchar(100) NOT NULL,
  `cantidad_prestamos` int(11) NOT NULL CHECK (`cantidad_prestamos` >= 0),
  `cuil` varchar(13) NOT NULL,
  `direccion` varchar(150) DEFAULT NULL,
  `email` varchar(100) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `razon_social` varchar(100) DEFAULT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `tipo_cliente` enum('CONSTRUCTORA','EMPRESA','INSTITUCION','PARTICULAR','PROFESIONAL') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `clientes`
--

INSERT INTO `clientes` (`id`, `apellido`, `cantidad_prestamos`, `cuil`, `direccion`, `email`, `nombre`, `razon_social`, `telefono`, `tipo_cliente`) VALUES
(1, 'Piquero', 1, '202020', 'Bauness', 'piquerojuan@gmail.com', 'Juan', 'Estudiante', '1126136244', 'PARTICULAR'),
(2, 'Aguirre', 1, '123456', 'Blanco encalada', 'pepe@gmail.com', 'Pepe', 'Trabajador', '44444444', 'EMPRESA'),
(3, 'Lombardi', 2, '986532', 'La pampa 2033', 'Lomba@gmail.com', 'Jose', 'Empresario', '11223344', 'EMPRESA'),
(4, 'Gutierrez', 1, '654321', 'Donado 2030', 'Guti@hotmail.com', 'Alberto', 'Trabajador', '', 'INSTITUCION'),
(5, 'Mendoza', 0, '1889900', 'Echeverria 2244', 'Lume@gmail.com', 'Lucia', 'Arquitecta', '11667788', 'CONSTRUCTORA');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `empleados`
--

DROP TABLE IF EXISTS `empleados`;
CREATE TABLE `empleados` (
  `id_empleado` int(11) NOT NULL,
  `apellido` varchar(100) NOT NULL,
  `cuil` varchar(13) NOT NULL,
  `email` varchar(100) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `password_hash` varchar(255) NOT NULL,
  `rol` enum('ADMINISTRADOR','EMPLEADO') NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `username` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `empleados`
--

INSERT INTO `empleados` (`id_empleado`, `apellido`, `cuil`, `email`, `nombre`, `password_hash`, `rol`, `telefono`, `username`) VALUES
(1, 'Sistema', '20000000000', 'admin@herramientas.local', 'Administrador', '$2a$10$FC.47aU2Wmj1CUKVVEzXQuYp5mF5/fU2pwYIKogun5LVogeHJmKnq', 'ADMINISTRADOR', NULL, 'admin'),
(3, 'Aguirre', '1234', 'jua@gmail.com', 'Juan', '$2a$10$tk02wU7MMe.VpB3OK6bZ1.WfWDcp/BOY3SfK2aKGMW1i5TzeNfpW6', 'EMPLEADO', '', 'juampiq'),
(4, 'Peposo', '1234567889999', 'pepi@gmail.com', 'Pepe', '$2a$10$djE6dzLO7iNB0F9pJNlfc.JalJzNFL9QGzJND1BQgsFbAsAw7pI3C', 'EMPLEADO', '', 'papa'),
(5, 'Alberti', '980786756', 'AlbertiMili@gmail.com', 'Milagros', '$2a$10$yTy3Jen73W35C75/78ys3uumTKvA80VAWTGH28Yiq3wLPYeoyLYmm', 'EMPLEADO', '', 'Mili'),
(6, 'Gacci', '18844562', 'Gacci@hotmail.com', 'Matias', '$2a$10$1adAbi.luD719BJgztFNi.0o7uHY4xNdDAizLUTz4HzFO8KVrOlxm', 'EMPLEADO', '2233300444', 'Matias');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `herramienta`
--

DROP TABLE IF EXISTS `herramienta`;
CREATE TABLE `herramienta` (
  `id` int(11) NOT NULL,
  `cantidad_disponible` int(11) NOT NULL CHECK (`cantidad_disponible` >= 0),
  `cantidad_prestada` int(11) NOT NULL CHECK (`cantidad_prestada` >= 0),
  `cantidad_prestamos` int(11) NOT NULL CHECK (`cantidad_prestamos` >= 0),
  `cantidad_total` int(11) NOT NULL CHECK (`cantidad_total` >= 0),
  `categoria` enum('ALBANILERIA','AUTOMOTRIZ','CORTE','ELECTRICAS','ELEVACION','JARDINERIA','LIMPIEZA','MANUALES','MEDICION','NEUMATICAS','OTROS','PERFORACION','PINTURA','SEGURIDAD','SOLDADURA') NOT NULL,
  `descripcion` varchar(150) NOT NULL,
  `estado` enum('DE_BAJA','DISPONIBLE') NOT NULL,
  `marca` varchar(100) NOT NULL,
  `modelo` varchar(100) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `precia_por_dia` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `herramienta`
--

INSERT INTO `herramienta` (`id`, `cantidad_disponible`, `cantidad_prestada`, `cantidad_prestamos`, `cantidad_total`, `categoria`, `descripcion`, `estado`, `marca`, `modelo`, `nombre`, `precia_por_dia`) VALUES
(1, 25, 5, 3, 30, 'MANUALES', 'martilla', 'DISPONIBLE', 'puepe', 'T-2', 'martillo', 25000.00),
(2, 27, 13, 5, 40, 'CORTE', 'Serrucha', 'DISPONIBLE', 'lucascio', '1-7', 'Serrucho', 15000.00),
(3, 36, 9, 2, 45, 'ELECTRICAS', 'Taladra', 'DISPONIBLE', 'lucascio', '1-7', 'Taladro', 45000.00),
(4, 16, 4, 2, 20, 'MANUALES', 'destornilla', 'DISPONIBLE', 'lucascio', 'p-3', 'destornillador', 15000.00);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `items_prestamo`
--

DROP TABLE IF EXISTS `items_prestamo`;
CREATE TABLE `items_prestamo` (
  `id` bigint(20) NOT NULL,
  `cantidad` int(11) NOT NULL CHECK (`cantidad` >= 1),
  `precio_por_dia` decimal(10,2) NOT NULL,
  `herramienta_id` int(11) NOT NULL,
  `prestamo_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `items_prestamo`
--

INSERT INTO `items_prestamo` (`id`, `cantidad`, `precio_por_dia`, `herramienta_id`, `prestamo_id`) VALUES
(1, 5, 25000.00, 1, 4),
(2, 2, 15000.00, 4, 5),
(3, 5, 25000.00, 1, 5),
(4, 5, 15000.00, 2, 6),
(5, 5, 45000.00, 3, 7),
(6, 4, 15000.00, 4, 7),
(7, 3, 15000.00, 2, 7),
(8, 4, 45000.00, 3, 8);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `prestamos`
--

DROP TABLE IF EXISTS `prestamos`;
CREATE TABLE `prestamos` (
  `id_prestamo` int(11) NOT NULL,
  `cantidad_dias` int(11) NOT NULL CHECK (`cantidad_dias` >= 1),
  `estado` enum('ACTIVO','ATRASADO','DEVUELTO') NOT NULL,
  `fecha_prestamo` date NOT NULL,
  `fecha_devolucion_prevista` date NOT NULL,
  `fecha_devolucion_real` date DEFAULT NULL,
  `importe_total` decimal(12,2) NOT NULL,
  `cliente_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `prestamos`
--

INSERT INTO `prestamos` (`id_prestamo`, `cantidad_dias`, `estado`, `fecha_prestamo`, `fecha_devolucion_prevista`, `fecha_devolucion_real`, `importe_total`, `cliente_id`) VALUES
(4, 20, 'ACTIVO', '2026-12-12', '2027-01-01', NULL, 2500000.00, 2),
(5, 15, 'DEVUELTO', '2026-12-02', '2026-12-17', '2026-12-12', 2325000.00, 4),
(6, 5, 'DEVUELTO', '2026-12-12', '2026-12-17', '2026-12-12', 375000.00, 3),
(7, 6, 'ACTIVO', '2026-12-02', '2026-12-08', NULL, 1980000.00, 1),
(8, 20, 'ACTIVO', '2026-12-12', '2027-01-01', NULL, 3600000.00, 3);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `clientes`
--
ALTER TABLE `clientes`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `empleados`
--
ALTER TABLE `empleados`
  ADD PRIMARY KEY (`id_empleado`);

--
-- Indices de la tabla `herramienta`
--
ALTER TABLE `herramienta`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `items_prestamo`
--
ALTER TABLE `items_prestamo`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `prestamos`
--
ALTER TABLE `prestamos`
  ADD PRIMARY KEY (`id_prestamo`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `clientes`
--
ALTER TABLE `clientes`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `empleados`
--
ALTER TABLE `empleados`
  MODIFY `id_empleado` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de la tabla `herramienta`
--
ALTER TABLE `herramienta`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `items_prestamo`
--
ALTER TABLE `items_prestamo`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT de la tabla `prestamos`
--
ALTER TABLE `prestamos`
  MODIFY `id_prestamo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
