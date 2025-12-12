package dao;

import model.Descompte;
import util.Connexio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// DAO per gestionar la taula Descomptes
public class DescompteDAO {

    public List<Descompte> llistarPerProducte(int producteId) throws SQLException {

        String sql = "SELECT * FROM Descomptes WHERE producte_id = ?";

        Connection conn = Connexio.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, producteId);
        ResultSet rs = stmt.executeQuery();

        List<Descompte> llista = new ArrayList<>();

        while (rs.next()) {
            llista.add(new Descompte(
                rs.getInt("id"),
                rs.getInt("producte_id"),
                rs.getString("tipus"),
                rs.getDouble("valor")
            ));
        }

        return llista;
    }
}
