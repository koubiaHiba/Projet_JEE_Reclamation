USE reclamation_db;

-- Mettre à jour les mots de passe avec les hash générés
UPDATE user SET password = '$2a$10$RDACmNqpx1N.GVpQ/jifHeJOJV7RH2vhQmq1WhDqX7zQROP.KyLW6' WHERE email = 'admin@fpn.ma';
UPDATE user SET password = '$2a$10$NTbc2rmPhepPykTDFg1fi.OqzVQmbGJocWsHFDYHTaeEyblEG30Fe' WHERE email = 'enseignant@fpn.ma';
UPDATE user SET password = '$2a$10$ZxvnXwY.e23KpvvtTCGibubnhr0n1ijb1VQ4O3VOC5Lg0j9pnjNlG' WHERE email = 'chef.info@fpn.ma';
UPDATE user SET password = '$2a$10$frW7m7sM6diJpa9oNl6vL.M23Dwr4LtZKDjzM9ZDcpDgl//9/jFD6' WHERE email = 'etudiant@fpn.ma';

-- Vérifier que les hash ont changé
SELECT id, email, LEFT(password, 10) AS hash_debut FROM user;


USE reclamation_db;

-- 1. Voir le chef et son département
SELECT u.id, u.email, cd.departement_id 
FROM user u
JOIN chefs_departement cd ON u.id = cd.user_id
WHERE u.email = 'chef.info@fpn.ma';

-- 2. Voir les réclamations existantes
SELECT id, etudiant_id, enseignant_id, chef_departement_id, statut, titre FROM reclamation;

-- 3. Voir les étudiants et leurs départements
SELECT u.id, u.email, e.departement_id 
FROM user u
JOIN etudiants e ON u.id = e.user_id
WHERE u.role = 'ETUDIANT';

-- 4. Voir les départements
SELECT * FROM departements;


USE reclamation_db;

-- 1. S'assurer que le chef est associé au département INFO (id=1)
UPDATE chefs_departement SET departement_id = 1 
WHERE user_id = (SELECT id FROM user WHERE email = 'chef.info@fpn.ma');

-- 2. S'assurer que l'étudiant est associé au département INFO (id=1)
UPDATE etudiants SET departement_id = 1 
WHERE user_id = (SELECT id FROM user WHERE email = 'etudiant@fpn.ma');

-- 3. S'assurer que les réclamations ont un chef_departement_id
UPDATE reclamation SET chef_departement_id = (
    SELECT user_id FROM chefs_departement WHERE departement_id = 1 LIMIT 1
)
WHERE chef_departement_id IS NULL;


USE reclamation_db;

-- Voir toutes les réclamations avec leurs associations
SELECT 
    r.id,
    r.titre,
    r.statut,
    u_etudiant.email AS etudiant,
    u_enseignant.email AS enseignant,
    u_chef.email AS chef
FROM reclamation r
LEFT JOIN etudiants e ON r.etudiant_id = e.user_id
LEFT JOIN user u_etudiant ON e.user_id = u_etudiant.id
LEFT JOIN enseignants ens ON r.enseignant_id = ens.user_id
LEFT JOIN user u_enseignant ON ens.user_id = u_enseignant.id
LEFT JOIN chefs_departement cd ON r.chef_departement_id = cd.user_id
LEFT JOIN user u_chef ON cd.user_id = u_chef.id;