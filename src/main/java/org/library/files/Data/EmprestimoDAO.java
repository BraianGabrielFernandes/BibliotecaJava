package org.library.files.Data;

import org.library.files.ConnectionFactory;
import org.library.files.Models.Emprestimo;

import java.sql.*;
import java.util.ArrayList;

public class EmprestimoDAO {
    public static ArrayList<Emprestimo> carregarEmprestimos() {
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM emprestimos");
             ResultSet rs = stmt.executeQuery()) {
            while(rs.next()){
                int id = rs.getInt("id");
                int idUsuario = rs.getInt("idusuario");
                int idLivro = rs.getInt("idlivro");

                emprestimos.add(new Emprestimo(id, idUsuario, idLivro));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return emprestimos;
    }

    public static int criarEmprestimo(int idLivro, int idUsuario) throws SQLException {
        int id = 0;
        try (Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO emprestimos(idlivro, idusuario) VALUES(?, ?)", Statement.RETURN_GENERATED_KEYS)){
            stmt.setInt(1, idLivro);
            stmt.setInt(2, idUsuario);

            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()) {
                while(rs.next()){
                    id = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return id;
    }

    public static void removerEmprestimo(Emprestimo emprestimo) throws SQLException {
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM emprestimos WHERE id = ?")){
            stmt.setInt(1, emprestimo.getId());
            stmt.executeUpdate();
        }catch (SQLException e){
            System.out.println("Erro");
        }
    }


}
