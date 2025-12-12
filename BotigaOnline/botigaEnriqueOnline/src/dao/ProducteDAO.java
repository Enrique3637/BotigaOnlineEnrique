package dao;

import model.Producte;
import util.Connexio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// DAO per gestionar la taula Productes
public class ProducteDAO {

    // Inserir un producte nou
    public void inserir(Producte p) throws SQLException {

        String sql = "INSERT INTO Productes (nom, preu, estoc) VALUES (?, ?, ?)";

        Connection conn = Connexio.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, p.getNom());
        stmt.setDouble(2, p.getPreu());
        stmt.setInt(3, p.getEstoc());

        stmt.executeUpdate();
    }

    // Llistar productes
    public List<Producte> llistar() throws SQLException {

        String sql = "SELECT * FROM Productes";

        Connection conn = Connexio.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        List<Producte> llista = new ArrayList<>();

        while (rs.next()) {
            Producte p = new Producte(
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getDouble("preu"),
                rs.getInt("estoc")
            );
            llista.add(p);
        }

        return llista;
    }

    // Actualitzar producte
    public void actualitzar(Producte p) throws SQLException {

        String sql = "UPDATE Productes SET nom=?, preu=?, estoc=? WHERE id=?";

        Connection conn = Connexio.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, p.getNom());
        stmt.setDouble(2, p.getPreu());
        stmt.setInt(3, p.getEstoc());
        stmt.setInt(4, p.getId());

        stmt.executeUpdate();
    }

    // Eliminar producte
    public void eliminar(int id) throws SQLException {

        String sql = "DELETE FROM Productes WHERE id=?";

        Connection conn = Connexio.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.executeUpdate();
    }
}
