-- MariaDB dump 10.19  Distrib 10.4.32-MariaDB, for Win64 (AMD64)
--
-- Host: localhost    Database: reclamation_db
-- ------------------------------------------------------
-- Server version	10.4.32-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `administrateurs`
--

DROP TABLE IF EXISTS `administrateurs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `administrateurs` (
  `niveau_acces` varchar(255) DEFAULT NULL,
  `user_id` bigint(20) NOT NULL,
  PRIMARY KEY (`user_id`),
  CONSTRAINT `administrateurs_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `administrateurs`
--

LOCK TABLES `administrateurs` WRITE;
/*!40000 ALTER TABLE `administrateurs` DISABLE KEYS */;
INSERT INTO `administrateurs` VALUES ('FULL',7);
/*!40000 ALTER TABLE `administrateurs` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `categories_reclamation`
--

DROP TABLE IF EXISTS `categories_reclamation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `categories_reclamation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `description` varchar(255) DEFAULT NULL,
  `nom` varchar(255) NOT NULL,
  `service_responsable` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `nom` (`nom`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categories_reclamation`
--

LOCK TABLES `categories_reclamation` WRITE;
/*!40000 ALTER TABLE `categories_reclamation` DISABLE KEYS */;
INSERT INTO `categories_reclamation` VALUES (1,'Réclamation concernant les notes','Réclamation de note','Enseignant du module'),(2,'Réclamation concernant les absences','Réclamation d\'absence','Enseignant du module'),(3,'Réclamation concernant les inscriptions','Réclamation d\'inscription','Administration'),(4,'Réclamation concernant les stages','Réclamation de stage','Chef de département'),(5,'Réclamation concernant les bourses','Réclamation de bourse','Administration'),(6,'Réclamation concernant l\'emploi du temps','Réclamation d\'emploi du temps','Administration'),(7,'Réclamation administrative','Réclamation administrative','Administration'),(8,'Autre type de réclamation','Autre','Chef de département');
/*!40000 ALTER TABLE `categories_reclamation` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chefs_departement`
--

DROP TABLE IF EXISTS `chefs_departement`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chefs_departement` (
  `user_id` bigint(20) NOT NULL,
  `departement_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `departement_id` (`departement_id`),
  CONSTRAINT `chefs_departement_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `chefs_departement_ibfk_2` FOREIGN KEY (`departement_id`) REFERENCES `departements` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chefs_departement`
--

LOCK TABLES `chefs_departement` WRITE;
/*!40000 ALTER TABLE `chefs_departement` DISABLE KEYS */;
INSERT INTO `chefs_departement` VALUES (9,1);
/*!40000 ALTER TABLE `chefs_departement` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `departements`
--

DROP TABLE IF EXISTS `departements`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `departements` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `code` varchar(255) NOT NULL,
  `nom` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `code` (`code`),
  UNIQUE KEY `nom` (`nom`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `departements`
--

LOCK TABLES `departements` WRITE;
/*!40000 ALTER TABLE `departements` DISABLE KEYS */;
INSERT INTO `departements` VALUES (1,'INFO','Informatique');
/*!40000 ALTER TABLE `departements` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `enseignants`
--

DROP TABLE IF EXISTS `enseignants`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `enseignants` (
  `specialite` varchar(255) DEFAULT NULL,
  `user_id` bigint(20) NOT NULL,
  `departement_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`user_id`),
  KEY `departement_id` (`departement_id`),
  CONSTRAINT `enseignants_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `enseignants_ibfk_2` FOREIGN KEY (`departement_id`) REFERENCES `departements` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `enseignants`
--

LOCK TABLES `enseignants` WRITE;
/*!40000 ALTER TABLE `enseignants` DISABLE KEYS */;
INSERT INTO `enseignants` VALUES ('Informatique',8,1);
/*!40000 ALTER TABLE `enseignants` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `etudiants`
--

DROP TABLE IF EXISTS `etudiants`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `etudiants` (
  `annee` int(11) DEFAULT NULL,
  `cne` varchar(255) DEFAULT NULL,
  `filiere` varchar(255) DEFAULT NULL,
  `user_id` bigint(20) NOT NULL,
  `departement_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `cne` (`cne`),
  KEY `departement_id` (`departement_id`),
  CONSTRAINT `etudiants_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `etudiants_ibfk_2` FOREIGN KEY (`departement_id`) REFERENCES `departements` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `etudiants`
--

LOCK TABLES `etudiants` WRITE;
/*!40000 ALTER TABLE `etudiants` DISABLE KEYS */;
INSERT INTO `etudiants` VALUES (3,'CNE123456','Informatique',4,1),(2,'CNE789012','Informatique',5,1),(3,'S138085000','SDSI',6,NULL);
/*!40000 ALTER TABLE `etudiants` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `filieres`
--

DROP TABLE IF EXISTS `filieres`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `filieres` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `code` varchar(255) NOT NULL,
  `nom` varchar(255) NOT NULL,
  `departement_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `code` (`code`),
  KEY `departement_id` (`departement_id`),
  CONSTRAINT `filieres_ibfk_1` FOREIGN KEY (`departement_id`) REFERENCES `departements` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `filieres`
--

LOCK TABLES `filieres` WRITE;
/*!40000 ALTER TABLE `filieres` DISABLE KEYS */;
INSERT INTO `filieres` VALUES (1,'INFO','Informatique',1);
/*!40000 ALTER TABLE `filieres` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `module_enseignant`
--

DROP TABLE IF EXISTS `module_enseignant`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `module_enseignant` (
  `module_id` bigint(20) NOT NULL,
  `enseignant_id` bigint(20) NOT NULL,
  PRIMARY KEY (`module_id`,`enseignant_id`),
  KEY `enseignant_id` (`enseignant_id`),
  CONSTRAINT `module_enseignant_ibfk_1` FOREIGN KEY (`module_id`) REFERENCES `modules` (`id`),
  CONSTRAINT `module_enseignant_ibfk_2` FOREIGN KEY (`enseignant_id`) REFERENCES `enseignants` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `module_enseignant`
--

LOCK TABLES `module_enseignant` WRITE;
/*!40000 ALTER TABLE `module_enseignant` DISABLE KEYS */;
/*!40000 ALTER TABLE `module_enseignant` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `modules`
--

DROP TABLE IF EXISTS `modules`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `modules` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `code` varchar(255) NOT NULL,
  `coefficient` int(11) DEFAULT NULL,
  `nom` varchar(255) NOT NULL,
  `departement_id` bigint(20) DEFAULT NULL,
  `enseignant_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `code` (`code`),
  KEY `departement_id` (`departement_id`),
  KEY `enseignant_id` (`enseignant_id`),
  CONSTRAINT `modules_ibfk_1` FOREIGN KEY (`departement_id`) REFERENCES `departements` (`id`),
  CONSTRAINT `modules_ibfk_2` FOREIGN KEY (`enseignant_id`) REFERENCES `enseignants` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `modules`
--

LOCK TABLES `modules` WRITE;
/*!40000 ALTER TABLE `modules` DISABLE KEYS */;
/*!40000 ALTER TABLE `modules` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pieces_jointes`
--

DROP TABLE IF EXISTS `pieces_jointes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `pieces_jointes` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `chemin` varchar(255) NOT NULL,
  `nom_fichier` varchar(255) NOT NULL,
  `taille` bigint(20) DEFAULT NULL,
  `type_fichier` varchar(255) DEFAULT NULL,
  `upload_date` datetime(6) DEFAULT NULL,
  `reclamation_id` bigint(20) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `reclamation_id` (`reclamation_id`),
  CONSTRAINT `pieces_jointes_ibfk_1` FOREIGN KEY (`reclamation_id`) REFERENCES `reclamation` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pieces_jointes`
--

LOCK TABLES `pieces_jointes` WRITE;
/*!40000 ALTER TABLE `pieces_jointes` DISABLE KEYS */;
/*!40000 ALTER TABLE `pieces_jointes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `reclamation`
--

DROP TABLE IF EXISTS `reclamation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `reclamation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `date_cloture` datetime(6) DEFAULT NULL,
  `date_depot` datetime(6) DEFAULT NULL,
  `date_miseajour` datetime(6) DEFAULT NULL,
  `description` varchar(2000) DEFAULT NULL,
  `motif_rejet` varchar(255) DEFAULT NULL,
  `reference` varchar(255) NOT NULL,
  `statut` enum('AFFECTEE','CLOTUREE','EN_ATTENTE','EN_TRAITEMENT','REPONDUE','REJETEE','VALIDEE') NOT NULL,
  `titre` varchar(255) NOT NULL,
  `categorie_id` bigint(20) NOT NULL,
  `chef_departement_id` bigint(20) DEFAULT NULL,
  `enseignant_id` bigint(20) DEFAULT NULL,
  `etudiant_id` bigint(20) NOT NULL,
  `module_id` bigint(20) DEFAULT NULL,
  `date_affectation` datetime(6) DEFAULT NULL,
  `date_debut_traitement` datetime(6) DEFAULT NULL,
  `date_reponse` datetime(6) DEFAULT NULL,
  `date_validation` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `reference` (`reference`),
  KEY `categorie_id` (`categorie_id`),
  KEY `chef_departement_id` (`chef_departement_id`),
  KEY `enseignant_id` (`enseignant_id`),
  KEY `etudiant_id` (`etudiant_id`),
  KEY `module_id` (`module_id`),
  CONSTRAINT `reclamation_ibfk_1` FOREIGN KEY (`categorie_id`) REFERENCES `categories_reclamation` (`id`),
  CONSTRAINT `reclamation_ibfk_2` FOREIGN KEY (`chef_departement_id`) REFERENCES `chefs_departement` (`user_id`),
  CONSTRAINT `reclamation_ibfk_3` FOREIGN KEY (`enseignant_id`) REFERENCES `enseignants` (`user_id`),
  CONSTRAINT `reclamation_ibfk_4` FOREIGN KEY (`etudiant_id`) REFERENCES `etudiants` (`user_id`),
  CONSTRAINT `reclamation_ibfk_5` FOREIGN KEY (`module_id`) REFERENCES `modules` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reclamation`
--

LOCK TABLES `reclamation` WRITE;
/*!40000 ALTER TABLE `reclamation` DISABLE KEYS */;
INSERT INTO `reclamation` VALUES (1,'2026-07-08 16:53:17.000000','2026-07-08 15:11:32.000000','2026-07-08 16:53:17.000000','demande de stage d\'ete',NULL,'REC-2026-FB041233','CLOTUREE','demande de Stage',4,9,8,6,NULL,'2026-07-08 16:49:17.000000','2026-07-08 16:50:27.000000',NULL,'2026-07-08 16:51:13.000000'),(2,NULL,'2026-07-08 15:12:21.000000','2026-07-08 15:12:21.000000','demande de relever des notes pour le semestre S2',NULL,'REC-2026-8DC2FA89','EN_ATTENTE','demande de relever des notes',1,9,NULL,6,NULL,NULL,NULL,NULL,NULL),(3,NULL,'2026-07-08 15:12:52.000000','2026-07-08 15:12:52.000000','demande d\'inscription au Master SDSI',NULL,'REC-2026-F406B691','EN_ATTENTE','demande d\'inscription au Master',3,9,NULL,6,NULL,NULL,NULL,NULL,NULL),(4,NULL,'2026-07-08 15:15:55.000000','2026-07-08 15:15:55.000000','Reclamation d\'emploi du temps',NULL,'REC-2026-630E41EF','EN_ATTENTE','Reclamation d\'emploi du temps',6,9,NULL,6,NULL,NULL,NULL,NULL,NULL),(5,NULL,'2026-07-08 16:36:09.000000','2026-07-08 16:36:09.000000','Ceci est un test pour le chef de département\r\n\r\n',NULL,'REC-2026-FE54BB89','EN_ATTENTE','Test réclamation chef',4,9,NULL,4,NULL,NULL,NULL,NULL,NULL);
/*!40000 ALTER TABLE `reclamation` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `reponse`
--

DROP TABLE IF EXISTS `reponse`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `reponse` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `contenu` text NOT NULL,
  `date_reponse` datetime(6) DEFAULT NULL,
  `enseignant_id` bigint(20) DEFAULT NULL,
  `reclamation_id` bigint(20) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `enseignant_id` (`enseignant_id`),
  KEY `reclamation_id` (`reclamation_id`),
  CONSTRAINT `reponse_ibfk_1` FOREIGN KEY (`enseignant_id`) REFERENCES `enseignants` (`user_id`),
  CONSTRAINT `reponse_ibfk_2` FOREIGN KEY (`reclamation_id`) REFERENCES `reclamation` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reponse`
--

LOCK TABLES `reponse` WRITE;
/*!40000 ALTER TABLE `reponse` DISABLE KEYS */;
INSERT INTO `reponse` VALUES (1,'D\'accord','2026-07-08 16:50:27.000000',8,1);
/*!40000 ALTER TABLE `reponse` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `date_creation` datetime(6) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `enabled` bit(1) NOT NULL,
  `nom` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `prenom` varchar(255) NOT NULL,
  `role` varchar(255) NOT NULL,
  `telephone` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (4,NULL,'etudiant@fpn.ma','','Mohamed','$2a$10$frW7m7sM6diJpa9oNl6vL.M23Dwr4LtZKDjzM9ZDcpDgl//9/jFD6','Ali','ETUDIANT','0612345681'),(5,NULL,'hiba@fpn.ma','','Hiba','$2a$10$NkM2pI9XqQxYzA1B2C3D4E5F6G7H8I9J0K1L2M3N4O5P6Q7R8S9T0U1V2W3','Koubia','ETUDIANT','0612345682'),(6,'2026-07-08 15:10:59.000000','hibakoubia@fpn.ma','','Koubia','$2a$10$xLL.Hx2FLBbDd4MKBjTrkuhuwTYu1zEfyfgZn0k/F6TyTMImhk.nq','Hiba','ETUDIANT',NULL),(7,NULL,'admin@fpn.ma','','Admin','$2a$10$RDACmNqpx1N.GVpQ/jifHeJOJV7RH2vhQmq1WhDqX7zQROP.KyLW6','System','ADMIN','0612345678'),(8,NULL,'enseignant@fpn.ma','','Karim','$2a$10$NTbc2rmPhepPykTDFg1fi.OqzVQmbGJocWsHFDYHTaeEyblEG30Fe','Ahmed','ENSEIGNANT','0612345679'),(9,NULL,'chef.info@fpn.ma','','Bennani','$2a$10$ZxvnXwY.e23KpvvtTCGibubnhr0n1ijb1VQ4O3VOC5Lg0j9pnjNlG','Said','CHEF_DEPARTEMENT','0612345680');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-07-08 17:56:50
