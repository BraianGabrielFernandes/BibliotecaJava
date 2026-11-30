package org.library.files.Data;
import org.library.files.ConnectionFactory;
import org.library.files.Models.Livro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class LivroDAO {
    public static void main(String[] args) throws SQLException {
    }

    public static ArrayList<Livro> carregarLivros() throws SQLException {
        ArrayList<Livro> livros = new ArrayList<>();
        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement("SELECT * FROM LIVROS");
                ResultSet rs = stmt.executeQuery();
        ) {
            while (rs.next()) {
                Livro livro = new Livro(rs.getInt("id"), rs.getString("autor"), rs.getString("titulo"), rs.getInt("anopublicacao"), rs.getBoolean("disponivel"));
                livros.add(livro);
            }

        } catch (SQLException e) {
            System.out.println("Erro");
        }
        System.out.println("Livros carregados com sucesso");
        return livros;
    }


    public static void emprestarLivro(Livro livro) {
        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement("UPDATE LIVROS SET disponivel = false WHERE id = ?");
        ) {
            stmt.setInt(1, livro.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
           e.printStackTrace();
        }
    }

    public static int adicionarLivro(String titulo, String autor, int anoPublicacao){
        int id = 0;
        try(
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement("INSERT INTO LIVROS(titulo, autor, anopublicacao) VALUES(?, ?, ?)", Statement.RETURN_GENERATED_KEYS)
                ) {
            stmt.setString(1, titulo);
            stmt.setString(2, autor);
            stmt.setInt(3, anoPublicacao);

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()){
                while(rs.next()){
                    id = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return id;
    }

    public static void atualizarLivro(Livro livro){
        try(Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement("UPDATE LIVROS SET titulo = ?, autor = ?, anoPublicacao = ?, disponivel WHERE id = ?");)
        {
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setInt(3, livro.getAnoPublicacao());
            stmt.setBoolean(4, livro.getDisponivel());
            stmt.setInt(5, livro.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void excluirLivro(Livro livro){
        try(Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement("DELETE FROM livros WHERE id = ?");)
        {
            stmt.setInt(1, livro.getId());
            stmt.executeUpdate();
        }
    catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}