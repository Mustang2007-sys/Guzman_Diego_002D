-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 15-12-2026 a las 21:50:15
-- Versión del servidor: 10.11.19-MariaDB
-- Versión de PHP: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `observatorio_oaas`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `descubrimiento`
--

CREATE TABLE `descubrimiento` (
  `codigo` varchar(7) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `fecha_creacion` date NOT NULL,
  `estado` varchar(30) NOT NULL,
  `empleado_rut` varchar(12) NOT NULL
) ;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `empleado`
--

CREATE TABLE `empleado` (
  `rut` varchar(12) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `telefono` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `estrella`
--

CREATE TABLE `estrella` (
  `codigo` varchar(7) NOT NULL,
  `tipo_estrella` varchar(25) NOT NULL,
  `temperatura_kelvin` double NOT NULL,
  `distancia_km` double NOT NULL
) ;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `galaxia`
--

CREATE TABLE `galaxia` (
  `codigo` varchar(7) NOT NULL,
  `tipo_galaxia` varchar(25) NOT NULL,
  `distancia_mpc` double NOT NULL,
  `cantidad_estrellas` bigint(20) NOT NULL
) ;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `planeta`
--

CREATE TABLE `planeta` (
  `codigo` varchar(7) NOT NULL,
  `tipo_planeta` varchar(25) NOT NULL,
  `masa_terrestre` double NOT NULL,
  `distancia_ua` double NOT NULL
) ;

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `descubrimiento`
--
ALTER TABLE `descubrimiento`
  ADD PRIMARY KEY (`codigo`),
  ADD KEY `descubrimiento_empleado_fk` (`empleado_rut`);

--
-- Indices de la tabla `empleado`
--
ALTER TABLE `empleado`
  ADD PRIMARY KEY (`rut`);

--
-- Indices de la tabla `estrella`
--
ALTER TABLE `estrella`
  ADD PRIMARY KEY (`codigo`);

--
-- Indices de la tabla `galaxia`
--
ALTER TABLE `galaxia`
  ADD PRIMARY KEY (`codigo`);

--
-- Indices de la tabla `planeta`
--
ALTER TABLE `planeta`
  ADD PRIMARY KEY (`codigo`);

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `descubrimiento`
--
ALTER TABLE `descubrimiento`
  ADD CONSTRAINT `descubrimiento_empleado_fk` FOREIGN KEY (`empleado_rut`) REFERENCES `empleado` (`rut`);

--
-- Filtros para la tabla `estrella`
--
ALTER TABLE `estrella`
  ADD CONSTRAINT `estrella_descubrimiento_fk` FOREIGN KEY (`codigo`) REFERENCES `descubrimiento` (`codigo`) ON DELETE CASCADE;

--
-- Filtros para la tabla `galaxia`
--
ALTER TABLE `galaxia`
  ADD CONSTRAINT `galaxia_descubrimiento_fk` FOREIGN KEY (`codigo`) REFERENCES `descubrimiento` (`codigo`) ON DELETE CASCADE;

--
-- Filtros para la tabla `planeta`
--
ALTER TABLE `planeta`
  ADD CONSTRAINT `planeta_descubrimiento_fk` FOREIGN KEY (`codigo`) REFERENCES `descubrimiento` (`codigo`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
