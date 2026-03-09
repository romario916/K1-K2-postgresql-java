--1)a) Le nombre de réparation effectuée par marque et modèle de voiture :
SELECT mv.marque,
       mv.modele,
       COUNT(r.id) AS nbre_reparation
FROM Reparation r
JOIN Modele_voiture mv
    ON r.id_modele_voiture = mv.id
GROUP BY mv.marque, mv.modele
ORDER BY mv.marque, mv.modele;


--b) Pourcentage de réparation par modèle (1 seule ligne)
SELECT
    ROUND(100.0 * COUNT(CASE WHEN mv.modele='RANGER' THEN 1 END) / COUNT(r.id),2) AS nbre_reparation_ranger,
    ROUND(100.0 * COUNT(CASE WHEN mv.modele='EVEREST' THEN 1 END) / COUNT(r.id),2) AS nbre_reparation_everest,
    ROUND(100.0 * COUNT(CASE WHEN mv.modele='YUKON' THEN 1 END) / COUNT(r.id),2) AS nbre_reparation_yukon,
    ROUND(100.0 * COUNT(CASE WHEN mv.modele='RAM' THEN 1 END) / COUNT(r.id),2) AS nbre_reparation_ram
FROM Reparation r
JOIN Modele_voiture mv
    ON r.id_modele_voiture = mv.id;


--c) Coût de réparation par marque et par mécanicien
SELECT mv.marque,
       m.nom AS nom_mecanicien,
       COALESCE(SUM(r.cout),0) AS cout_reparation
FROM Mecanicien m
JOIN Modele_voiture mv
    ON m.marque = mv.marque
LEFT JOIN Reparation r
    ON r.id_mecanicien = m.id
    AND r.id_modele_voiture = mv.id
GROUP BY mv.marque, m.nom
ORDER BY mv.marque, m.nom;


--d) Mécanicien qui a rapporté le moins d’argent
SELECT m.nom AS mecanicien,
       SUM(r.cout) AS cout_reparation_rapporte
FROM Mecanicien m
JOIN Reparation r
    ON m.id = r.id_mecanicien
GROUP BY m.nom
ORDER BY cout_reparation_rapporte ASC
LIMIT 1;

