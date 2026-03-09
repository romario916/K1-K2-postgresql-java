--1)a) Nombre de pièces vendues par marque
SELECT mv.marque,
       SUM(v.quantite) AS nbre_piece
FROM Vente v
JOIN Piece_auto p
    ON v.id_piece_auto = p.id
JOIN Modele_voiture mv
    ON p.id_modele_voiture = mv.id
GROUP BY mv.marque
ORDER BY mv.marque;

--b) Nombre de pièces vendues par modèle (1 seule ligne)
SELECT
SUM(CASE WHEN mv.modele='GETZ' THEN v.quantite ELSE 0 END) AS nbre_getz,
SUM(CASE WHEN mv.modele='PRIDE' THEN v.quantite ELSE 0 END) AS nbre_pride,
SUM(CASE WHEN mv.modele='LACETTI' THEN v.quantite ELSE 0 END) AS nbre_lacetti
FROM Vente v
JOIN Piece_auto p
    ON v.id_piece_auto = p.id
JOIN Modele_voiture mv
    ON p.id_modele_voiture = mv.id;

--c) Prix total de pièces vendues pour la marque KIA
SELECT SUM(p.prix * v.quantite) AS prix_total_kia
FROM Vente v
JOIN Piece_auto p
    ON v.id_piece_auto = p.id
JOIN Modele_voiture mv
    ON p.id_modele_voiture = mv.id
WHERE mv.marque = 'KIA';