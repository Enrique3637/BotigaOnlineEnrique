package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexio {

    // Constants per evitar repetir la configuracio en cada classe
    private static final String URL = "jdbc:mysql://localhost:3306/botiga";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    // Retorna una connexio activa a la base de dades
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
