package org.library.files.Data;

import org.library.files.ConnectionFactory;
import org.library.files.Models.Usuario;

import java.sql.*;
import java.util.ArrayList;

public class UsuarioDAO {
    public static void main(String[] args) {
    }

    public static ArrayList<Usuario> carregarUsuarios() throws SQLException {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM usuarios");
            ResultSet rs = stmt.executeQuery();
        )
        {
            while(rs.next()){
               int id = rs.getInt("id");
               String nome = rs.getString("nome");

                Usuario usuario = new Usuario(id, nome);
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return usuarios;
    }

    public static int criarUsuario(String nome){
        int id = 0;
        try( Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO usuarios(nome) VALUES (?)", Statement.RETURN_GENERATED_KEYS);
        ){
            stmt.setString(1, nome);

            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()){
                while (rs.next()){
                    id = rs.getInt(1);}
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return id;
    }


}
