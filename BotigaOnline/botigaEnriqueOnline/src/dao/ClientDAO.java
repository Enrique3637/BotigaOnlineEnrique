package dao;

import model.Client;
import util.Connexio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// DAO encarregat de totes les operacions CRUD sobre la taula Clients
public class ClientDAO {

    // Inserir un nou client
    public void inserir(Client c) throws SQLException {

        String sql = "INSERT INTO Clients (nom, correu) VALUES (?, ?)";

        Connection conn = Connexio.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, c.getNom());
        stmt.setString(2, c.getCorreu());

        stmt.executeUpdate();
    }

    // Llistar tots els clients
    public List<Client> llistar() throws SQLException {

        String sql = "SELECT * FROM Clients";

        Connection conn = Connexio.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        List<Client> llista = new ArrayList<>();

        while (rs.next()) {
            Client c = new Client(
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getString("correu")
            );
            llista.add(c);
        }

        return llista;
    }

    // Actualitzar un client existent
    public void actualitzar(Client c) throws SQLException {

        String sql = "UPDATE Clients SET nom=?, correu=? WHERE id=?";

        Connection conn = Connexio.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, c.getNom());
        stmt.setString(2, c.getCorreu());
        stmt.setInt(3, c.getId());

        stmt.executeUpdate();
    }

    // Eliminar un client per id
    public void eliminar(int id) throws SQLException {

        String sql = "DELETE FROM Clients WHERE id=?";

        Connection conn = Connexio.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setInt(1, id);

        stmt.executeUpdate();
    }
}
