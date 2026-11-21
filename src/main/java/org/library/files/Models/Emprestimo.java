package org.library.files.Models;

public class Emprestimo {
    int id;
    int idUsuario;
    int idLivro;

    public Emprestimo(int id, int idUsuario, int idLivro){
        this.id = id;
        this.idUsuario = idUsuario;
        this.idLivro = idLivro;
    }

    public int getId() {
        return id;
    }

    public int getIdLivro() {
        return idLivro;
    }

    public int getIdUsuario() {
        return idUsuario;
    }
}
