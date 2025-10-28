-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : ven. 30 mai 2025 à 08:49
-- Version du serveur : 10.4.32-MariaDB
-- Version de PHP : 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `ems`
--

-- --------------------------------------------------------

--
-- Structure de la table `catering`
--

CREATE TABLE `catering` (
  `catering_id` char(5) NOT NULL,
  `name` varchar(30) DEFAULT NULL,
  `contact` varchar(30) DEFAULT NULL,
  `specialty` varchar(30) DEFAULT NULL,
  `days` decimal(38,0) DEFAULT NULL,
  `charges` decimal(38,0) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `catering`
--

INSERT INTO `catering` (`catering_id`, `name`, `contact`, `specialty`, `days`, `charges`) VALUES
('75001', 'Rahmouni', '0516-788456', 'Desi', 30, 18000),
('75002', 'Chouaa', '0606-797851', 'Continental', 20, 16000),
('75003', 'Benmfadal traiteur', '0701-399124', 'Desi', 10, 11000);

-- --------------------------------------------------------

--
-- Structure de la table `customer`
--

CREATE TABLE `customer` (
  `cust_id` char(5) NOT NULL,
  `name` varchar(30) DEFAULT NULL,
  `cnic` varchar(20) DEFAULT NULL,
  `age` double DEFAULT NULL,
  `phone_no` varchar(30) DEFAULT NULL,
  `email` varchar(30) DEFAULT NULL,
  `account_number` varchar(20) DEFAULT NULL,
  `priority_status` decimal(38,0) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `customer`
--

INSERT INTO `customer` (`cust_id`, `name`, `cnic`, `age`, `phone_no`, `email`, `account_number`, `priority_status`) VALUES
('10001', 'Hassaan Alami', '32201-482843-4', 20, '0601-258435', 'alami.hassan@gmail.com', '023113566', 1),
('10002', 'Ahmed Kader', '22345-674839-4', 43, '0601-258434', 'kader.ahmed@yahoo.com', '046773566', 2),
('10003', 'Sara Ismail', '32345-678429-5', 33, '0601-258438', 'ssismail@gmail.com', '023676785', 3),
('10004', 'Souhail Lamine', '32344-675629-5', 18, '0601-258439', 'lamine.souhayl@gmail.com', '023676485', 3),
('10005', 'Adnane Elhajji', '32344-698759-5', 20, '0601-258433', 'elhajji.adnane@gmail.com', '0234426485', 1),
('10006', 'Sanae Ali', '32344-675629-5', 21, '0601-258436', 'sanae.ali@gmail.com', '023676485', 3),
('10007', 'Fahd Maati', '32344-675629-5', 22, '0601-258432', 'maati.fahd@gmail.com', '023676485', 3),
('10008', 'Youssra elhajoui', '32344-675629-5', 21, '0601-258431', 'youssra.elhajoui@gmail.com', '023676485', 3),
('10009', 'Najoua Yaakoub', '32344-675629-5', 21, '0601-258433', 'najoua.yaakoub@gmail.com', '023676485', 3),
('10010', 'Sana Khan', '32344-675629-5', 22, '0601-258413', 'sanakhan_17@outlook.com', '023676485', 1),
('10011', 'Jalal Aidoun', '32344-675629-5', 37, '0601-258453', 'aidoun123@yahoo.com', '023676485', 3),
('10012', 'Ramzi Talal', '32344-675629-5', 23, '0601-258473', 'ramzi.talal@gmail.com', '023676485', 3),
('10013', 'Mohamed Ali', '32344-675629-5', 20, '0601-258403', 'mohamed@gmail.com', '023676485', 3),
('10014', 'Lamiae Erossi', '32344-675629-5', 18, '0601-258433', 'lamiae.erossi@gmail.com', '023676485', 3),
('10015', 'NADA ELMOURABET', '23', 22, '0601-258233', 'nada@gmail.com', '008923746', 1),
('10016', 'NADA NADA', '765', 24, '0601-252433', 'nada.elmourabet@etu.uae.ac.ma', '0089853746', 1),
('10017', 'nada nada', '364', 22, '0601-298433', 'nadaelmourabet@gmail.com', '0089853741', 1),
('10018', 'Dalal Saadi', '3498', 19, '0601-268433', 'dalal@gmail.com', '0089853754', 1);

-- --------------------------------------------------------

--
-- Structure de la table `customerpass`
--

CREATE TABLE `customerpass` (
  `cust_id` char(5) NOT NULL,
  `password` varchar(30) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `customerpass`
--

INSERT INTO `customerpass` (`cust_id`, `password`) VALUES
('10001', '10001'),
('10002', '10002'),
('10003', '10003'),
('10004', '10004'),
('10005', '10005'),
('10006', '10006'),
('10007', '10007'),
('10008', '10008'),
('10009', '10009'),
('10010', '10010'),
('10011', '10011'),
('10012', '10012'),
('10013', '10013'),
('10014', '10014'),
('10015', 'nada123'),
('10016', 'nada123'),
('10017', 'nada123'),
('10018', 'dalal123da');

-- --------------------------------------------------------

--
-- Structure de la table `employee`
--

CREATE TABLE `employee` (
  `emp_id` char(5) NOT NULL,
  `name` varchar(30) DEFAULT NULL,
  `dob` date DEFAULT NULL,
  `email` varchar(30) DEFAULT NULL,
  `phone_no` varchar(30) DEFAULT NULL,
  `cnic` varchar(20) DEFAULT NULL,
  `account_number` varchar(20) DEFAULT NULL,
  `wage_type` varchar(10) DEFAULT NULL,
  `wage_rate` decimal(10,0) DEFAULT NULL,
  `points` decimal(10,0) DEFAULT NULL,
  `mgr_id` char(5) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `employee`
--

INSERT INTO `employee` (`emp_id`, `name`, `dob`, `email`, `phone_no`, `cnic`, `account_number`, `wage_type`, `wage_rate`, `points`, `mgr_id`) VALUES
('20001', 'Nada Manager', '2000-03-16', 'nada@yahoo.com', '0630-336430', '1242-532450', '934545', 'Monthly', 10000, 800, NULL),
('20002', 'Ahmed Adnane', '2001-04-12', 'adnane@gmail.com', '0630-336444', '3323-322938475', '765434567', 'Hourly', 2000, 600, '20001'),
('20003', 'Dalal Elmourabet', '2002-03-03', 'dalal@gmail.com', '0630-336437', '42201-499398', '456945541', 'Monthly', 1000, 40, '20002');

-- --------------------------------------------------------

--
-- Structure de la table `employeepass`
--

CREATE TABLE `employeepass` (
  `emp_id` char(5) NOT NULL,
  `password` varchar(30) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `employeepass`
--

INSERT INTO `employeepass` (`emp_id`, `password`) VALUES
('20001', '20001'),
('20002', '20002'),
('20003', '20003');

-- --------------------------------------------------------

--
-- Structure de la table `event`
--

CREATE TABLE `event` (
  `event_id` varchar(20) NOT NULL,
  `name` varchar(100) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  `event_date` date DEFAULT NULL,
  `guests` int(11) DEFAULT NULL,
  `total_cost` int(11) DEFAULT NULL,
  `starting_time` varchar(10) DEFAULT NULL,
  `ending_time` varchar(10) DEFAULT NULL,
  `cust_id` varchar(20) DEFAULT NULL,
  `venue_id` varchar(20) DEFAULT NULL,
  `studio_id` varchar(20) DEFAULT NULL,
  `menu_id` varchar(20) DEFAULT NULL,
  `catering_id` varchar(20) DEFAULT NULL,
  `media_id` varchar(20) DEFAULT NULL,
  `approved` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `event`
--

INSERT INTO `event` (`event_id`, `name`, `type`, `event_date`, `guests`, `total_cost`, `starting_time`, `ending_time`, `cust_id`, `venue_id`, `studio_id`, `menu_id`, `catering_id`, `media_id`, `approved`) VALUES
('20001', 'Sara\'s Hanna', 'Hanna', '2025-08-24', 150, 45000, '7 pm', '11 pm', '10001', '88883', '44002', '10003', '75002', '56790', 1),
('20002', 'Ali\'s Engagement', 'Engagement', '2025-06-30', 34, 21000, '1 pm', '4 pm', '10002', '88884', '44002', '10004', '75002', '56791', 1),
('20003', 'Sanae\'s Birthday', 'Birthday', '2025-05-30', 100, 75000, '7 pm', '11 pm', '10003', '88885', '44004', '10005', '75001', '56792', 1),
('20004', 'Leila\'s Enagement', 'Engagement', '2025-12-30', 90, 40000, '4 pm', '9 pm', '10004', '88885', '44003', '10005', '75002', '56791', 1),
('20005', 'Badr\' Baby Shower', 'Baby Shower', '2025-06-26', 50, 15000, '7 pm', '11 pm', '10005', '88884', '44002', '10003', '75001', '56790', 1),
('20006', 'Ali\'s Weeding', 'Mariage', '2025-12-29', 34, 21000, '12 pm', '2 pm', '10006', '88883', '44003', '10004', '75001', '56792', 1),
('20007', 'Salmi\'s Treat', 'Treat', '2025-08-27', 10, 10000, '7 pm', '11 pm', '10007', '88885', '44004', '10003', '75002', '56791', 1),
('20008', 'Aimen\'s Enagement', 'Engagement', '2020-12-28', 100, 25000, '9 pm', '12 pm', '10008', '88884', '44004', '10004', '75003', '56790', 1),
('20010', 'Musa\'s Graduation', '', '2021-01-06', 120, 21000, '1 pm', '4 pm', '10010', '88883', '44002', '10003', '75003', '56792', 1),
('20011', 'Hassan\'s Wedding', 'Mariage', '2025-07-02', 700, 1400000, '1 pm', '5 pm', '10011', '88884', '44002', '10005', '75002', '56792', 1),
('20012', 'Adil\'s Birthday', 'Birthday', '2025-07-05', 290, 200000, '6 pm', '10 pm', '10012', '88885', '44002', '10005', '75003', '56790', 1),
('20013', 'Lina\'s Aqeeqa', 'Aqeqa', '2025-06-03', 90, 45000, '10 am', '1 pm', '10013', '88883', '44004', '10005', '75003', '56791', 1);

-- --------------------------------------------------------

--
-- Structure de la table `media_requirements`
--

CREATE TABLE `media_requirements` (
  `media_id` char(5) NOT NULL,
  `photography` tinyint(4) DEFAULT NULL,
  `videography` tinyint(4) DEFAULT NULL,
  `album` tinyint(4) DEFAULT NULL,
  `drone` tinyint(4) DEFAULT NULL,
  `crane` tinyint(4) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `media_requirements`
--

INSERT INTO `media_requirements` (`media_id`, `photography`, `videography`, `album`, `drone`, `crane`) VALUES
('56790', 1, 0, 1, 0, 1),
('56791', 1, 1, 1, 1, 1),
('56792', 1, 1, 0, 0, 0),
('56793', 1, 1, 1, 0, 0),
('56794', 1, 1, 1, 0, 0),
('56795', 0, 0, 0, 0, 0),
('56796', 1, 1, 0, 0, 0),
('56797', 0, 1, 1, 0, 0),
('56798', 1, 1, 1, 0, 0),
('56799', 1, 1, 1, 1, 1),
('56800', 1, 1, 1, 1, 1),
('56801', 1, 1, 0, 0, 0),
('56802', 1, 1, 0, 0, 0),
('56803', 1, 1, 1, 1, 1),
('56804', 1, 1, 1, 1, 1);

-- --------------------------------------------------------

--
-- Structure de la table `menu`
--

CREATE TABLE `menu` (
  `menu_id` char(5) NOT NULL,
  `rice` varchar(100) DEFAULT NULL,
  `bread` varchar(100) DEFAULT NULL,
  `protein` varchar(100) DEFAULT NULL,
  `coke` tinyint(4) DEFAULT NULL,
  `miranda` tinyint(4) DEFAULT NULL,
  `sprite` tinyint(4) DEFAULT NULL,
  `water` tinyint(4) DEFAULT NULL,
  `dryfruit` tinyint(4) DEFAULT NULL,
  `sugarfree` tinyint(4) DEFAULT NULL,
  `icecream` tinyint(4) DEFAULT NULL,
  `cake` tinyint(4) DEFAULT NULL,
  `cost` decimal(38,0) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `menu`
--

INSERT INTO `menu` (`menu_id`, `rice`, `bread`, `protein`, `coke`, `miranda`, `sprite`, `water`, `dryfruit`, `sugarfree`, `icecream`, `cake`, `cost`) VALUES
('10003', 'Rfissa, Riz au safran', 'Khobz beldi', 'Djej mhamar, Pastilla au poulet', 1, 0, 1, 0, 1, 0, 1, 0, 60000),
('10004', 'Seffa, Riz aux épices', 'Batbout, Msemen', 'Mechoui, Pastilla fruits de mer, Kefta', 1, 1, 0, 1, 0, 0, 1, 0, 100000),
('10005', 'Seffa, Riz nature', 'Khobz beldi', 'Tagine d’agneau, Pastilla au pigeon', 1, 1, 1, 0, 1, 0, 1, 0, 100000),
('10006', '', '', 'Poisson frit, Pastilla fruits de mer', 0, 1, 0, 0, 1, 0, 1, 0, 55000),
('10007', '', '', 'Brochettes de poulet', 0, 1, 1, 0, 1, 0, 0, 0, 33000),
('10008', 'Rfissa', 'Batbout', 'Poisson grillé', 1, 0, 1, 0, 0, 0, 0, 1, 58500),
('10009', '', 'Msemen', 'Kefta', 1, 0, 0, 0, 0, 0, 0, 1, 32000),
('10010', 'Passtilla', 'Tandoori', '', 0, 0, 0, 0, 1, 0, 0, 0, 22500),
('10011', 'Passtilla', '', '', 0, 0, 0, 0, 1, 0, 0, 0, 18000),
('10012', 'Passtilla', 'Lebanese', 'Beef', 1, 0, 0, 0, 0, 0, 1, 0, 43000),
('10013', 'Egg-fried', 'Tandoori', 'Beef', 0, 1, 0, 0, 0, 0, 1, 0, 36500);

-- --------------------------------------------------------

--
-- Structure de la table `studio`
--

CREATE TABLE `studio` (
  `studio_id` char(5) NOT NULL,
  `name` varchar(30) DEFAULT NULL,
  `contact_info` varchar(30) DEFAULT NULL,
  `cost` decimal(38,0) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `studio`
--

INSERT INTO `studio` (`studio_id`, `name`, `contact_info`, `cost`) VALUES
('44002', 'Studio HXN', '0501-666635', 4500),
('44003', 'Studio Amal', '0601-666637', 3000),
('44004', 'Mahassine Photography', '0703-124853', 3400),
('44005', 'Aymane Photography', '0504-124853', 2000);

-- --------------------------------------------------------

--
-- Structure de la table `venue`
--

CREATE TABLE `venue` (
  `venue_id` char(5) NOT NULL,
  `name` varchar(20) DEFAULT NULL,
  `location` varchar(50) DEFAULT NULL,
  `address` varchar(100) DEFAULT NULL,
  `max_capacity` decimal(38,0) DEFAULT NULL,
  `description` varchar(200) DEFAULT NULL,
  `category` varchar(30) DEFAULT NULL,
  `contact_info` varchar(30) DEFAULT NULL,
  `cost` decimal(38,0) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `venue`
--

INSERT INTO `venue` (`venue_id`, `name`, `location`, `address`, `max_capacity`, `description`, `category`, `contact_info`, `cost`) VALUES
('88883', 'Ahram', 'Tétouan', 'Rue malaliene', 200, NULL, 'Riverside', '0601103009', 40000),
('88884', 'Qasr Azohor', 'Tétouan', 'Medina', 100, NULL, 'Outdoor', '0690078601', 11000),
('88885', 'Qasr Aarass', 'Tétouan', 'Rue Malalienne', 150, NULL, 'Indoor', '0633199221', 50000);

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `catering`
--
ALTER TABLE `catering`
  ADD PRIMARY KEY (`catering_id`);

--
-- Index pour la table `customer`
--
ALTER TABLE `customer`
  ADD PRIMARY KEY (`cust_id`);

--
-- Index pour la table `customerpass`
--
ALTER TABLE `customerpass`
  ADD PRIMARY KEY (`cust_id`);

--
-- Index pour la table `employee`
--
ALTER TABLE `employee`
  ADD PRIMARY KEY (`emp_id`);

--
-- Index pour la table `employeepass`
--
ALTER TABLE `employeepass`
  ADD PRIMARY KEY (`emp_id`);

--
-- Index pour la table `event`
--
ALTER TABLE `event`
  ADD PRIMARY KEY (`event_id`);

--
-- Index pour la table `media_requirements`
--
ALTER TABLE `media_requirements`
  ADD PRIMARY KEY (`media_id`);

--
-- Index pour la table `menu`
--
ALTER TABLE `menu`
  ADD PRIMARY KEY (`menu_id`);

--
-- Index pour la table `studio`
--
ALTER TABLE `studio`
  ADD PRIMARY KEY (`studio_id`);

--
-- Index pour la table `venue`
--
ALTER TABLE `venue`
  ADD PRIMARY KEY (`venue_id`);

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `customerpass`
--
ALTER TABLE `customerpass`
  ADD CONSTRAINT `customerpass_ibfk_1` FOREIGN KEY (`cust_id`) REFERENCES `customer` (`cust_id`);

--
-- Contraintes pour la table `employeepass`
--
ALTER TABLE `employeepass`
  ADD CONSTRAINT `employeepass_ibfk_1` FOREIGN KEY (`emp_id`) REFERENCES `employee` (`emp_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
