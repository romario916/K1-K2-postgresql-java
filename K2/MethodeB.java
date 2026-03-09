package K2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MethodeB {
    public VenteModele getNombrePieceParModele() {

    VenteModele obj = new VenteModele();

    String sql = """
        SELECT
        SUM(CASE WHEN mv.modele='GETZ' THEN v.quantite ELSE 0 END) AS nbre_getz,
        SUM(CASE WHEN mv.modele='PRIDE' THEN v.quantite ELSE 0 END) AS nbre_pride,
        SUM(CASE WHEN mv.modele='LACETTI' THEN v.quantite ELSE 0 END) AS nbre_lacetti
        FROM Vente v
        JOIN Piece_auto p
            ON v.id_piece_auto = p.id
        JOIN Modele_voiture mv
            ON p.id_modele_voiture = mv.id
    """;

    try(Connection conn = dbConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {

        if(rs.next()) {

            obj.setNbreGetz(rs.getInt("nbre_getz"));
            obj.setNbrePride(rs.getInt("nbre_pride"));
            obj.setNbreLacetti(rs.getInt("nbre_lacetti"));
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return obj;
}
}
