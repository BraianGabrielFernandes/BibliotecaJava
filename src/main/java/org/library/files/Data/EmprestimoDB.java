package org.library.files.Data;
import org.library.files.Models.Emprestimo;
import org.library.files.Models.Usuario;

import java.io.*;
import java.util.ArrayList;


public class EmprestimoDB {
    public static final String Arquivo = "src\\main\\java\\org\\library\\files\\emprestimos.txt";
    public static void escreverTXT(String content){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(Arquivo, true))) {
            bw.write(content);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<String> lerTXT() {
        String linha;
        ArrayList<String> lista = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(Arquivo))){
            while ((linha = br.readLine()) != null){
                lista.add(linha);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return lista;
    }

    public static ArrayList<Emprestimo> carregarEmprestimos(){
        ArrayList<String> EmprestimosSalvos = UsuarioDB.lerTXT();
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();
        for(String objeto:EmprestimosSalvos){
            if (objeto.isBlank()) {
                continue;
            }

            String[] atr = objeto.split(";");
            Emprestimo instancia = new Emprestimo(Integer.parseInt(atr[0]), Integer.parseInt(atr[1]), Integer.parseInt(atr[2]));
            emprestimos.add(instancia);
        }
        return emprestimos;
    }

    public static void reescreverTXT(ArrayList<Emprestimo> emprestimos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(Arquivo))) {
        } catch (Exception e) {
            e.printStackTrace();
        }
        for (Emprestimo emprestimo:emprestimos) {
            UsuarioDB.escreverTXT(
                    emprestimo.getId() + ";" +
                            emprestimo.getIdUsuario() + ";" +
                            emprestimo.getIdLivro()
            );
        }
    }
}


