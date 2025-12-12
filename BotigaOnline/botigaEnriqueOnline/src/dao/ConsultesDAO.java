package dao;

import util.Connexio;

import java.sql.*;

// DAO per consultes complexes amb JOIN
public class ConsultesDAO {

    // Llista totes les comandes d un client amb totes les seves linies
    public void llistarComandesClient(int clientId) throws SQLException {

        String sql =
            "SELECT c.id AS comanda_id, c.data, c.total, " +
            "p.nom AS producte, l.quantitat, l.preuUnitari " +
            "FROM Comandes c " +
            "JOIN LiniesComanda l ON c.id = l.comanda_id " +
            "JOIN Productes p ON p.id = l.producte_id " +
            "WHERE c.client_id = ? " +
            "ORDER BY c.id";

        Connection conn = Connexio.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, clientId);

        ResultSet rs = stmt.executeQuery();

        int lastId = -1;

        while (rs.next()) {
            int id = rs.getInt("comanda_id");

            if (id != lastId) {
                System.out.println("Comanda ID: " + id);
                System.out.println("Data: " + rs.getString("data"));
                lastId = id;
            }

            System.out.println(
                "  " + rs.getString("producte") + "   x" +
                rs.getInt("quantitat") + "   " +
                rs.getDouble("preuUnitari")
            );

            if (rs.isLast()) {
                System.out.println("Total: " + rs.getDouble("total"));
            }
        }
    }
}
