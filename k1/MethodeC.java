package k1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MethodeC {
    public List<CoutReparation> getCoutReparationParMecanicien() {

    List<CoutReparation> list = new ArrayList<>();

    String sql = """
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
    """;

    try(Connection conn = dbConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {

        while(rs.next()) {

            CoutReparation obj = new CoutReparation();

            obj.setMarque(rs.getString("marque"));
            obj.setNomMecanicien(rs.getString("nom_mecanicien"));
            obj.setCoutReparation(rs.getDouble("cout_reparation"));

            list.add(obj);
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return list;
}
}
