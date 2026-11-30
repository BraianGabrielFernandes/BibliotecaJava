package org.library.files;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

public class ConnectionFactory {
    private static final String url = "jdbc:postgresql://localhost:5433/biblioteca";
    private static final String usuario = "Seu usuario aqui";
    private static final String senha = "Sua senha aqui";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url, usuario, senha);
    }

    static void main(String[] args){
        try (Connection conn = getConnection()) {
            System.out.println("Conexão bem sucedida!");
        } catch (SQLException e) {
            System.err.println("Erro na conexão: " + e.getMessage());
        }
    }
}
