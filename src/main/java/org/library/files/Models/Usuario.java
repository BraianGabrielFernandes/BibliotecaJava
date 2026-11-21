package org.library.files.Models;
import java.util.ArrayList;

public class Usuario {
    final private int id;
    private String nome;

    public Usuario (int id, String nome){
        this.id = id;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String toString(){
        return this.getNome();
    }
}
