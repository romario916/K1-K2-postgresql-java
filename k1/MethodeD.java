package k1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MethodeD {
    public MecanicienRentable getMecanicienMoinsRentable() {

    MecanicienRentable obj = new MecanicienRentable();

    String sql = """
        SELECT m.nom AS mecanicien,
               SUM(r.cout) AS cout_reparation_rapporte
        FROM Mecanicien m
        JOIN Reparation r
            ON m.id = r.id_mecanicien
        GROUP BY m.nom
        ORDER BY cout_reparation_rapporte ASC
        LIMIT 1
    """;

    try(Connection conn = dbConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {

        if(rs.next()) {

            obj.setMecanicien(rs.getString("mecanicien"));
            obj.setCoutReparationRapporte(rs.getDouble("cout_reparation_rapporte"));
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return obj;
}
}
