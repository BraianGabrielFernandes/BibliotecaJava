package org.library.files.Models;



public class Livro {
    final private int id;
    final private String autor;
    final private String titulo;
    final private int anoPublicacao;
    private boolean disponivel;

    public Livro (int id, String autor, String titulo, int anoPublicacao, boolean disponivel){
        this.id = id;
        this.autor = autor;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = disponivel;
    }

    public Livro(int id, String autor, String titulo, int anoPublicacao) {
        this.id = id;
        this.autor = autor;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true; // Inicialmente, o livro está disponível
    }

    /* Getters e Setters */
    public int getId(){ return id;}

    public boolean getDisponivel() {return disponivel;}

    public String getAutor() {
        return autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public String toString() {
        return
                "autor - '" + autor + '\'' +
                ", titulo - '" + titulo + '\'' +
                ", ano de publicação - " + anoPublicacao +
                ", disponível - " + disponivel;

    }
}
