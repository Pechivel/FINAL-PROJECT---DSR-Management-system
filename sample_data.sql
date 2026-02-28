USE dsr_db;

-- Insert Locations
INSERT INTO locations (id, name, type, parent_id) VALUES
(1, 'Avadi Police Commissionerate', 'CITY', NULL),
(2, 'Avadi District', 'DISTRICT', 1),
(3, 'Redhills District', 'DISTRICT', 1),
(4, 'Avadi Range', 'RANGE', 2),
(5, 'Ambattur Range', 'RANGE', 2),
(6, 'T2 Ambattur Estate PS', 'STATION', 5),
(7, 'T3 Korattur PS', 'STATION', 5);

-- Insert Users (Passwords are 'password' encoded in bcrypt)
-- DGP Role
INSERT INTO users (username, password_hash, full_name, role, location_id) VALUES
('dgp_admin', '$2a$10$nJwOON.b5H0j20X/T1KkKewq/rM30U.GvJwD27r.J69U/j8v1wD/.', 'Director General of Police', 'DGP', 1),
('crb_avadi', '$2a$10$nJwOON.b5H0j20X/T1KkKewq/rM30U.GvJwD27r.J69U/j8v1wD/.', 'Crime Record Bureau Avadi', 'CRB', 1),
('acp_ambattur', '$2a$10$nJwOON.b5H0j20X/T1KkKewq/rM30U.GvJwD27r.J69U/j8v1wD/.', 'ACP Ambattur', 'ACP', 5),
('sho_t2', '$2a$10$nJwOON.b5H0j20X/T1KkKewq/rM30U.GvJwD27r.J69U/j8v1wD/.', 'Inspector T2 PS', 'PS', 6);
