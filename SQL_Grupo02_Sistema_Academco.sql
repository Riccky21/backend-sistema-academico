CREATE DATABASE  IF NOT EXISTS `grupo02_sistema_academico` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `grupo02_sistema_academico`;
-- MySQL dump 10.13  Distrib 8.0.30, for Win64 (x86_64)
--
-- Host: localhost    Database: grupo02_sistema_academico
-- ------------------------------------------------------
-- Server version	8.0.30

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `catalogo`
--

DROP TABLE IF EXISTS `catalogo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `catalogo` (
  `idCatalogo` int NOT NULL AUTO_INCREMENT,
  `descripcion` text,
  `estado` varchar(45) DEFAULT '1',
  PRIMARY KEY (`idCatalogo`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `catalogo`
--

LOCK TABLES `catalogo` WRITE;
/*!40000 ALTER TABLE `catalogo` DISABLE KEYS */;
INSERT INTO `catalogo` VALUES (1,'Nivel Académico','1'),(2,'Período Académico','1'),(3,'Estado Matrícula','1'),(4,'Tipo Documento','1'),(5,'Jornada','1'),(6,'Área Curso','1'),(7,'Carrera','1'),(8,'Tipo Contrato','1');
/*!40000 ALTER TABLE `catalogo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `curso`
--

DROP TABLE IF EXISTS `curso`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `curso` (
  `idCurso` int NOT NULL AUTO_INCREMENT,
  `idNivel` int NOT NULL,
  `idAreaCurso` int NOT NULL,
  `codigoCurso` varchar(20) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `creditos` int DEFAULT '3',
  `estado` varchar(45) DEFAULT '1',
  PRIMARY KEY (`idCurso`),
  KEY `idNivel` (`idNivel`),
  KEY `idAreaCurso` (`idAreaCurso`),
  CONSTRAINT `curso_ibfk_1` FOREIGN KEY (`idNivel`) REFERENCES `datacatalogo` (`idDataCatalogo`),
  CONSTRAINT `curso_ibfk_2` FOREIGN KEY (`idAreaCurso`) REFERENCES `datacatalogo` (`idDataCatalogo`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `curso`
--

LOCK TABLES `curso` WRITE;
/*!40000 ALTER TABLE `curso` DISABLE KEYS */;
INSERT INTO `curso` VALUES (1,1,10,'CUR-01','Programación Java',4,'1'),(2,1,11,'CUR-02','Base de Datos SQL',4,'1'),(3,1,10,'CUR-03','Arquitectura Web',3,'1'),(4,2,12,'CUR-04','Gestión ITIL',3,'1'),(5,2,11,'CUR-05','Inteligencia de Negocios',4,'1');
/*!40000 ALTER TABLE `curso` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `datacatalogo`
--

DROP TABLE IF EXISTS `datacatalogo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `datacatalogo` (
  `idDataCatalogo` int NOT NULL AUTO_INCREMENT,
  `descripcion` text,
  `estado` varchar(45) DEFAULT '1',
  `idCatalogo` int NOT NULL,
  PRIMARY KEY (`idDataCatalogo`),
  KEY `idCatalogo` (`idCatalogo`),
  CONSTRAINT `datacatalogo_ibfk_1` FOREIGN KEY (`idCatalogo`) REFERENCES `catalogo` (`idCatalogo`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `datacatalogo`
--

LOCK TABLES `datacatalogo` WRITE;
/*!40000 ALTER TABLE `datacatalogo` DISABLE KEYS */;
INSERT INTO `datacatalogo` VALUES (1,'Pregrado','1',1),(2,'Postgrado','1',1),(3,'2026-I','1',2),(4,'2026-II','1',2),(5,'Registrada','1',3),(6,'Aprobada','1',3),(7,'Retirada','1',3),(8,'Mañana','1',5),(9,'Noche','1',5),(10,'Desarrollo de Software','1',6),(11,'Datos e Inteligencia de Negocios','1',6),(12,'Gestión y Procesos','1',6),(13,'Ingeniería de Sistemas','1',7),(14,'Administración','1',7),(15,'Contabilidad','1',7),(16,'Derecho','1',7),(17,'Ingeniería Civil','1',7),(18,'Tiempo Completo','1',8),(19,'Tiempo Parcial','1',8);
/*!40000 ALTER TABLE `datacatalogo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `estudiante`
--

DROP TABLE IF EXISTS `estudiante`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `estudiante` (
  `idEstudiante` int NOT NULL AUTO_INCREMENT,
  `idUsuario` int NOT NULL,
  `idCarrera` int NOT NULL,
  `codigoEstudiante` varchar(20) NOT NULL,
  `carrera` varchar(100) DEFAULT NULL,
  `estado` varchar(45) DEFAULT '1',
  PRIMARY KEY (`idEstudiante`),
  KEY `idUsuario` (`idUsuario`),
  KEY `idCarrera` (`idCarrera`),
  CONSTRAINT `estudiante_ibfk_1` FOREIGN KEY (`idUsuario`) REFERENCES `usuario` (`idUsuario`),
  CONSTRAINT `estudiante_ibfk_2` FOREIGN KEY (`idCarrera`) REFERENCES `datacatalogo` (`idDataCatalogo`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `estudiante`
--

LOCK TABLES `estudiante` WRITE;
/*!40000 ALTER TABLE `estudiante` DISABLE KEYS */;
INSERT INTO `estudiante` VALUES (1,3,13,'EST-202601','Ingeniería de Sistemas','1'),(2,4,14,'EST-202602','Administración','1'),(3,1,15,'EST-202603','Contabilidad','1'),(4,2,16,'EST-202604','Derecho','1'),(5,5,17,'EST-202605','Ingeniería Civil','1');
/*!40000 ALTER TABLE `estudiante` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `matricula`
--

DROP TABLE IF EXISTS `matricula`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `matricula` (
  `idMatricula` int NOT NULL AUTO_INCREMENT,
  `idEstudiante` int NOT NULL,
  `idSeccion` int NOT NULL,
  `idEstadoMatricula` int NOT NULL,
  `fechaMatricula` datetime DEFAULT CURRENT_TIMESTAMP,
  `montoPago` decimal(10,2) DEFAULT '0.00',
  PRIMARY KEY (`idMatricula`),
  KEY `idEstudiante` (`idEstudiante`),
  KEY `idSeccion` (`idSeccion`),
  KEY `idEstadoMatricula` (`idEstadoMatricula`),
  CONSTRAINT `matricula_ibfk_1` FOREIGN KEY (`idEstudiante`) REFERENCES `estudiante` (`idEstudiante`),
  CONSTRAINT `matricula_ibfk_2` FOREIGN KEY (`idSeccion`) REFERENCES `seccion` (`idSeccion`),
  CONSTRAINT `matricula_ibfk_3` FOREIGN KEY (`idEstadoMatricula`) REFERENCES `datacatalogo` (`idDataCatalogo`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `matricula`
--

LOCK TABLES `matricula` WRITE;
/*!40000 ALTER TABLE `matricula` DISABLE KEYS */;
INSERT INTO `matricula` VALUES (1,1,1,5,'2026-03-01 10:00:00',350.00),(2,1,2,6,'2026-03-01 10:15:00',350.00),(3,2,1,6,'2026-03-02 11:30:00',350.00),(4,3,3,5,'2026-03-03 09:20:00',400.00),(5,4,4,7,'2026-03-04 14:10:00',380.00);
/*!40000 ALTER TABLE `matricula` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `opcion`
--

DROP TABLE IF EXISTS `opcion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `opcion` (
  `idOpcion` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(45) DEFAULT NULL,
  `estado` varchar(45) DEFAULT '1',
  `ruta` text,
  `tipo` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`idOpcion`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `opcion`
--

LOCK TABLES `opcion` WRITE;
/*!40000 ALTER TABLE `opcion` DISABLE KEYS */;
INSERT INTO `opcion` VALUES (1,'Gestión Usuarios','1','crudUsuario','1'),(2,'Gestión Cursos','1','crudCurso','1'),(3,'Matrícula','1','registroMatricula','1'),(4,'Notas','1','ingresoNotas','1'),(5,'Reportes','1','reportes','1');
/*!40000 ALTER TABLE `opcion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `profesor`
--

DROP TABLE IF EXISTS `profesor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `profesor` (
  `idProfesor` int NOT NULL AUTO_INCREMENT,
  `idUsuario` int NOT NULL,
  `idTipoContrato` int NOT NULL,
  `codigoProfesor` varchar(20) NOT NULL,
  `especialidad` varchar(100) DEFAULT NULL,
  `estado` varchar(45) DEFAULT '1',
  PRIMARY KEY (`idProfesor`),
  KEY `idUsuario` (`idUsuario`),
  KEY `idTipoContrato` (`idTipoContrato`),
  CONSTRAINT `profesor_ibfk_1` FOREIGN KEY (`idUsuario`) REFERENCES `usuario` (`idUsuario`),
  CONSTRAINT `profesor_ibfk_2` FOREIGN KEY (`idTipoContrato`) REFERENCES `datacatalogo` (`idDataCatalogo`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `profesor`
--

LOCK TABLES `profesor` WRITE;
/*!40000 ALTER TABLE `profesor` DISABLE KEYS */;
INSERT INTO `profesor` VALUES (1,2,18,'DOC-1001','Desarrollo de Software','1'),(2,5,18,'DOC-1002','Bases de Datos','1'),(3,1,19,'DOC-1003','Redes y Comunicaciones','1'),(4,3,19,'DOC-1004','Gestión de Proyectos','1'),(5,4,19,'DOC-1005','Algoritmos','1');
/*!40000 ALTER TABLE `profesor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `rol`
--

DROP TABLE IF EXISTS `rol`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `rol` (
  `idRol` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(45) DEFAULT NULL,
  `estado` varchar(45) DEFAULT '1',
  PRIMARY KEY (`idRol`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `rol`
--

LOCK TABLES `rol` WRITE;
/*!40000 ALTER TABLE `rol` DISABLE KEYS */;
INSERT INTO `rol` VALUES (1,'Administrador','1'),(2,'Profesor','1'),(3,'Estudiante','1'),(4,'Coordinador','1'),(5,'Tesorero','1');
/*!40000 ALTER TABLE `rol` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `rol_has_opcion`
--

DROP TABLE IF EXISTS `rol_has_opcion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `rol_has_opcion` (
  `idrol` int NOT NULL,
  `idopcion` int NOT NULL,
  PRIMARY KEY (`idrol`,`idopcion`),
  KEY `idopcion` (`idopcion`),
  CONSTRAINT `rol_has_opcion_ibfk_1` FOREIGN KEY (`idrol`) REFERENCES `rol` (`idRol`),
  CONSTRAINT `rol_has_opcion_ibfk_2` FOREIGN KEY (`idopcion`) REFERENCES `opcion` (`idOpcion`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `rol_has_opcion`
--

LOCK TABLES `rol_has_opcion` WRITE;
/*!40000 ALTER TABLE `rol_has_opcion` DISABLE KEYS */;
INSERT INTO `rol_has_opcion` VALUES (1,1),(1,2),(1,3),(3,3),(2,4);
/*!40000 ALTER TABLE `rol_has_opcion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `seccion`
--

DROP TABLE IF EXISTS `seccion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `seccion` (
  `idSeccion` int NOT NULL AUTO_INCREMENT,
  `idCurso` int NOT NULL,
  `idProfesor` int NOT NULL,
  `idPeriodo` int NOT NULL,
  `idJornada` int NOT NULL,
  `aula` varchar(20) DEFAULT NULL,
  `estado` varchar(45) DEFAULT '1',
  PRIMARY KEY (`idSeccion`),
  KEY `idCurso` (`idCurso`),
  KEY `idProfesor` (`idProfesor`),
  KEY `idPeriodo` (`idPeriodo`),
  KEY `idJornada` (`idJornada`),
  CONSTRAINT `seccion_ibfk_1` FOREIGN KEY (`idCurso`) REFERENCES `curso` (`idCurso`),
  CONSTRAINT `seccion_ibfk_2` FOREIGN KEY (`idProfesor`) REFERENCES `profesor` (`idProfesor`),
  CONSTRAINT `seccion_ibfk_3` FOREIGN KEY (`idPeriodo`) REFERENCES `datacatalogo` (`idDataCatalogo`),
  CONSTRAINT `seccion_ibfk_4` FOREIGN KEY (`idJornada`) REFERENCES `datacatalogo` (`idDataCatalogo`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `seccion`
--

LOCK TABLES `seccion` WRITE;
/*!40000 ALTER TABLE `seccion` DISABLE KEYS */;
INSERT INTO `seccion` VALUES (1,1,1,3,8,'Aula 301','1'),(2,2,2,3,8,'Aula 302','1'),(3,3,1,3,9,'Lab 101','1'),(4,4,3,4,9,'Aula 405','1'),(5,5,2,4,8,'Lab 102','1');
/*!40000 ALTER TABLE `seccion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `idUsuario` int NOT NULL AUTO_INCREMENT,
  `nombres` varchar(100) DEFAULT NULL,
  `apellidos` varchar(100) DEFAULT NULL,
  `dni` varchar(8) DEFAULT NULL,
  `login` varchar(15) DEFAULT NULL,
  `password` varchar(200) DEFAULT NULL,
  `correo` varchar(45) DEFAULT NULL,
  `fechaRegistro` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`idUsuario`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'Admin','Sistema','00000000','admin','$2a$10$AEHJ2pMn4iZc7J3gxDAV4e6NeVIHZ/OV06Mu4WymMEez385y2OVIW','admin@edu.pe','2026-01-01 08:00:00'),(2,'Juan','Pérez','45871234','jperez','$2a$10$AEHJ2pMn4iZc7J3gxDAV4e6NeVIHZ/OV06Mu4WymMEez385y2OVIW','jperez@edu.pe','2026-01-02 08:00:00'),(3,'Maria','Gomez','71234568','mgomez','$2a$10$AEHJ2pMn4iZc7J3gxDAV4e6NeVIHZ/OV06Mu4WymMEez385y2OVIW','mgomez@edu.pe','2026-01-03 08:00:00'),(4,'Pedro','Castillo','10293847','pcastillo','$2a$10$AEHJ2pMn4iZc7J3gxDAV4e6NeVIHZ/OV06Mu4WymMEez385y2OVIW','pcastillo@edu.pe','2026-01-04 08:00:00'),(5,'Ana','Flores','98765432','aflores','$2a$10$AEHJ2pMn4iZc7J3gxDAV4e6NeVIHZ/OV06Mu4WymMEez385y2OVIW','aflores@edu.pe','2026-01-05 08:00:00');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario_has_rol`
--

DROP TABLE IF EXISTS `usuario_has_rol`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario_has_rol` (
  `idUsuario` int NOT NULL,
  `idRol` int NOT NULL,
  PRIMARY KEY (`idUsuario`,`idRol`),
  KEY `idRol` (`idRol`),
  CONSTRAINT `usuario_has_rol_ibfk_1` FOREIGN KEY (`idUsuario`) REFERENCES `usuario` (`idUsuario`),
  CONSTRAINT `usuario_has_rol_ibfk_2` FOREIGN KEY (`idRol`) REFERENCES `rol` (`idRol`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario_has_rol`
--

LOCK TABLES `usuario_has_rol` WRITE;
/*!40000 ALTER TABLE `usuario_has_rol` DISABLE KEYS */;
INSERT INTO `usuario_has_rol` VALUES (1,1),(2,2),(5,2),(3,3),(4,3);
/*!40000 ALTER TABLE `usuario_has_rol` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-11-11 23:59:57
