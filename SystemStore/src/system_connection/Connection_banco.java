package system_connection;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connection_banco {
    // Ajuste usuário e senha conforme MySQL local
    private static final String URL = "jdbc:mysql://localhost:3306/systemstore_db";
    private static final String USER = "root";
    private static final String PASS = "suasenha";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            throw new RuntimeException("Erro na conexão com o banco: ", e);
        }
    }
}