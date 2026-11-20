package org.library.files.Data;
import org.library.files.Models.Livro;

import java.io.*;
import java.util.ArrayList;


public class Persistencia {
    public static final String livrosArquivo = "src\\main\\java\\org\\library\\files\\livros.txt";

    public static void escreverTXT(String content) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(livrosArquivo, true))) {
            bw.write(content);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<String> lerTXT() {
        String linha;
        ArrayList<String> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(livrosArquivo))) {
            while ((linha = br.readLine()) != null) {
                lista.add(linha);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public static ArrayList<Livro> LivrosPersistencia() {
        ArrayList<String> livrosTxt = Persistencia.lerTXT();
        ArrayList<Livro> livros = new ArrayList<>();

        for (String livro : livrosTxt) {
            if (livro.isBlank()) {
                continue;
            }
            String[] atr = livro.split(";");
            Livro instancia = new Livro(Integer.parseInt(atr[0]), atr[1], atr[2], Integer.parseInt(atr[3]), Boolean.parseBoolean(atr[4]));
            livros.add(instancia);
        }

        return livros;
    }

    public static void ReescreverTXT(ArrayList<Livro> livros) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(livrosArquivo))) {
        } catch (IOException e) {
            e.printStackTrace();
        }
        for (Livro livro : livros) {
            Persistencia.escreverTXT(
                    livro.getId() + ";" +
                            livro.getAutor() + ";" +
                            livro.getTitulo() + ";" +
                            livro.getAnoPublicacao() + ";" +
                            livro.getDisponivel()
            );
        }
    }
}

