package org.library.files.Data;
import org.library.files.Models.Usuario;

import java.io.*;
import java.util.ArrayList;


public class UsuarioDB {
    public static final String usuarioArquivo = "src\\main\\java\\org\\library\\files\\usuarios.txt";
    public static void escreverTXT(String content){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(usuarioArquivo, true))) {
            bw.write(content);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<String> lerTXT() {
        String linha;
        ArrayList<String> lista = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(usuarioArquivo))){
            while ((linha = br.readLine()) != null){
                lista.add(linha);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return lista;
    }

    public static ArrayList<Usuario> carregarUsuarios(){
        ArrayList<String> usuariosSalvos = UsuarioDB.lerTXT();
        ArrayList<Usuario> usuarios = new ArrayList<>();
        for(String objeto:usuariosSalvos){
            if (objeto.isBlank()) {
                continue;
            }

            String[] atr = objeto.split(";");
            Usuario instancia = new Usuario(Integer.parseInt(atr[0]), atr[1]);
            usuarios.add(instancia);
        }
        return usuarios;
    }

    public static void reescreverTXT(ArrayList<Usuario> usuarios) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(usuarioArquivo))) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        for (Usuario usuario:usuarios) {
            UsuarioDB.escreverTXT(
                    usuario.getId() + ";" +
                            usuario.getNome()
            );
        }
    }
}

