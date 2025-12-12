package dao;

import model.Comanda;
import model.LiniaComanda;
import util.Connexio;

import java.sql.*;

// DAO encarregat de crear comandes amb transaccions
public class ComandaDAO {

    public void crearComanda(Comanda com) throws SQLException {

        String sqlInsertComanda ="INSERT INTO Comandes (client_id, total) VALUES (?, ?)";

        String sqlInsertLinia = "INSERT INTO LiniesComanda (comanda_id, producte_id, quantitat, preuUnitari) VALUES (?, ?, ?, ?)";

        Connection conn = Connexio.getConnection();
        conn.setAutoCommit(false);  // inici transaccio

        try {
            // Inserim la comanda buida
            PreparedStatement stmtCom = conn.prepareStatement(sqlInsertComanda, Statement.RETURN_GENERATED_KEYS);
            stmtCom.setInt(1, com.getClientId());
            stmtCom.setDouble(2, 0);  // total provisional
            stmtCom.executeUpdate();

            ResultSet keys = stmtCom.getGeneratedKeys();
            keys.next();
            int comandaId = keys.getInt(1);
            com.setId(comandaId);

            double total = 0;

            // Inserim linies
            for (LiniaComanda l : com.getLinies()) {

                PreparedStatement stmtLinia = conn.prepareStatement(sqlInsertLinia);
                stmtLinia.setInt(1, comandaId);
                stmtLinia.setInt(2, l.getProducteId());
                stmtLinia.setInt(3, l.getQuantitat());
                stmtLinia.setDouble(4, l.getPreuUnitari());
                stmtLinia.executeUpdate();

                total += l.getPreuUnitari() * l.getQuantitat();
            }

            // Actualitzem total de la comanda
            PreparedStatement stmtTotal = conn.prepareStatement(
                "UPDATE Comandes SET total=? WHERE id=?"
            );
            stmtTotal.setDouble(1, total);
            stmtTotal.setInt(2, comandaId);
            stmtTotal.executeUpdate();

            conn.commit(); // final transaccio

        } catch (SQLException e) {

            conn.rollback(); // revertir tot en cas d error
            throw e;

        } finally {
            conn.setAutoCommit(true);
            conn.close();
        }
    }
}
