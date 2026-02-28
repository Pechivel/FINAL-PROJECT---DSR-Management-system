USE dsr_db;

SET FOREIGN_KEY_CHECKS=0;
TRUNCATE TABLE users;
TRUNCATE TABLE locations;
SET FOREIGN_KEY_CHECKS=1;

-- Insert Commissionerate
INSERT INTO locations (id, name, type, parent_id) VALUES
(1, 'Avadi Police Commissionerate', 'COMMISSIONERATE', NULL),

-- Insert Districts
(2, 'Avadi District', 'DISTRICT', 1),
(3, 'Redhills District', 'DISTRICT', 1),

-- Insert Ranges (Avadi District = 2)
(4, 'Avadi Range', 'RANGE', 2),
(5, 'SRMC Range', 'RANGE', 2),
(6, 'Poonamallee Range', 'RANGE', 2),
(7, 'Pattabiram Range', 'RANGE', 2),

-- Insert Ranges (Redhills District = 3)
(8, 'Ambattur Range', 'RANGE', 3),
(9, 'Redhills Range', 'RANGE', 3),
(10, 'Manali Range', 'RANGE', 3),
(11, 'Ennore Range', 'RANGE', 3),

-- Avadi Range Stations (Parent = 4)
(12, 'T6 Avadi PS (L&O)', 'STATION', 4),
(13, 'T6 Avadi PS (Crime)', 'STATION', 4),
(14, 'T7 Avadi Tank Factory PS (L&O)', 'STATION', 4),
(15, 'T7 Avadi Tank Factory PS (Crime)', 'STATION', 4),
(16, 'T10 Thirumullaivoyal PS (L&O)', 'STATION', 4),
(17, 'T10 Thirumullaivoyal PS (Crime)', 'STATION', 4),
(18, 'W29 Avadi AWPS', 'STATION', 4),

-- SRMC Range Stations (Parent = 5)
(19, 'T5 Thiruverkadu PS (L&O)', 'STATION', 5),
(20, 'T5 Thiruverkadu PS (Crime)', 'STATION', 5),
(21, 'T14 Mangadu PS (L&O)', 'STATION', 5),
(22, 'T14 Mangadu PS (Crime)', 'STATION', 5),
(23, 'T15 SRMC PS (L&O)', 'STATION', 5),
(24, 'T15 SRMC PS (Crime)', 'STATION', 5),
(25, 'T17 Moulivakkam PS (L&O)', 'STATION', 5),
(26, 'T17 Moulivakkam PS (Crime)', 'STATION', 5),
(27, 'W34 SRMC AWPS', 'STATION', 5),

-- Poonamallee Range Stations (Parent = 6)
(28, 'B4 Sevvapet PS (L&O)', 'STATION', 6),
(29, 'B4 Sevvapet PS (Crime)', 'STATION', 6),
(30, 'B7 Vellavedu PS (L&O)', 'STATION', 6),
(31, 'B7 Vellavedu PS (Crime)', 'STATION', 6),
(32, 'T12 Poonamallee PS (L&O)', 'STATION', 6),
(33, 'T12 Poonamallee PS (Crime)', 'STATION', 6),
(34, 'T16 Nazarathpet PS (L&O)', 'STATION', 6),
(35, 'T16 Nazarathpet PS (Crime)', 'STATION', 6),
(36, 'W30 Poonamallee AWPS', 'STATION', 6),

-- Pattabiram Range Stations (Parent = 7)
(37, 'T8 Muthapudupet PS (L&O)', 'STATION', 7),
(38, 'T8 Muthapudupet PS (Crime)', 'STATION', 7),
(39, 'T9 Pattabiram PS (L&O)', 'STATION', 7),
(40, 'T9 Pattabiram PS (Crime)', 'STATION', 7),
(41, 'T11 Thiruninravur PS (L&O)', 'STATION', 7),
(42, 'T11 Thiruninravur PS (Crime)', 'STATION', 7),
(43, 'W37 Pattabiram AWPS', 'STATION', 7),

-- Ambattur Range Stations (Parent = 8)
(44, 'T1 Ambattur PS (L&O)', 'STATION', 8),
(45, 'T1 Ambattur PS (Crime)', 'STATION', 8),
(46, 'T2 Ambattur Estate PS (L&O)', 'STATION', 8),
(47, 'T2 Ambattur Estate PS (Crime)', 'STATION', 8),
(48, 'T3 Korattur PS (L&O)', 'STATION', 8),
(49, 'T3 Korattur PS (Crime)', 'STATION', 8),
(50, 'T4 Puthur PS (L&O)', 'STATION', 8),
(51, 'T4 Puthur PS (Crime)', 'STATION', 8),
(52, 'W28 Ambattur AWPS', 'STATION', 8),

-- Redhills Range Stations (Parent = 9)
(53, 'E3 Minjur PS (L&O)', 'STATION', 9),
(54, 'E3 Minjur PS (Crime)', 'STATION', 9),
(55, 'E4 Kattur PS (L&O)', 'STATION', 9),
(56, 'E4 Kattur PS (Crime)', 'STATION', 9),
(57, 'E5 Sholavaram PS (L&O)', 'STATION', 9),
(58, 'E5 Sholavaram PS (Crime)', 'STATION', 9),
(59, 'M4 Redhills PS (L&O)', 'STATION', 9),
(60, 'M4 Redhills PS (Crime)', 'STATION', 9),

-- Manali Range Stations (Parent = 10)
(61, 'M2 MM Colony PS (L&O)', 'STATION', 10),
(62, 'M2 MM Colony PS (Crime)', 'STATION', 10),
(63, 'M6 Manali PS (L&O)', 'STATION', 10),
(64, 'M6 Manali PS (Crime)', 'STATION', 10),
(65, 'M7 Manali New Town (L&O)', 'STATION', 10),
(66, 'M7 Manali New Town (Crime)', 'STATION', 10),
(67, 'W34 Ennore AWPS', 'STATION', 10),

-- Ennore Range Stations (Parent = 11)
(68, 'M5 Ennore PS (L&O)', 'STATION', 11),
(69, 'M5 Ennore PS (Crime)', 'STATION', 11),
(70, 'M8 Santhankadu PS (L&O)', 'STATION', 11),
(71, 'M8 Santhankadu PS (Crime)', 'STATION', 11);

-- Re-insert default users
INSERT INTO users (username, password_hash, full_name, role, location_id) VALUES
('dgp_admin', '$2a$10$nJwOON.b5H0j20X/T1KkKewq/rM30U.GvJwD27r.J69U/j8v1wD/.', 'Cop Commissioner of Police', 'DGP', 1),
('crb_avadi', '$2a$10$nJwOON.b5H0j20X/T1KkKewq/rM30U.GvJwD27r.J69U/j8v1wD/.', 'Crime Record Bureau Avadi', 'CRB', 1),
('acp_ambattur', '$2a$10$nJwOON.b5H0j20X/T1KkKewq/rM30U.GvJwD27r.J69U/j8v1wD/.', 'ACP Ambattur Range', 'ACP', 8),
('dcp_avadi', '$2a$10$nJwOON.b5H0j20X/T1KkKewq/rM30U.GvJwD27r.J69U/j8v1wD/.', 'DCP Avadi District', 'DCP', 2),
('sho_t2', '$2a$10$nJwOON.b5H0j20X/T1KkKewq/rM30U.GvJwD27r.J69U/j8v1wD/.', 'Inspector T2 Ambattur Estate (L&O)', 'PS', 46);
