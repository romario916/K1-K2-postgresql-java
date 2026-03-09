package K2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MethodeA {
    public List<VenteMarque> getNombrePieceParMarque() {

    List<VenteMarque> list = new ArrayList<>();

    String sql = """
        SELECT mv.marque,
               SUM(v.quantite) AS nbre_piece
        FROM Vente v
        JOIN Piece_auto p
            ON v.id_piece_auto = p.id
        JOIN Modele_voiture mv
            ON p.id_modele_voiture = mv.id
        GROUP BY mv.marque
    """;

    try(Connection conn = dbConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {

        while(rs.next()) {

            VenteMarque obj = new VenteMarque();

            obj.setMarque(rs.getString("marque"));
            obj.setNbrePiece(rs.getInt("nbre_piece"));

            list.add(obj);
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return list;
}
}
