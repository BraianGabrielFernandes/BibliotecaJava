package org.library.files.Models;
import org.library.files.Data.EmprestimoDB;
import org.library.files.Data.Persistencia;
import org.library.files.Data.UsuarioDB;

import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {
    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();
    Scanner input = new Scanner(System.in);

    public int proximoId(){
        int maiorId = 0;
        for (Livro livro:getLivros()) {
            if (livro.getId() > maiorId) {
                maiorId = livro.getId();
            }
        }
        return maiorId + 1;
    };

    public ArrayList<Livro> getLivros() {
        return this.livros;
    }

    public void setLivros() {
        this.livros = Persistencia.LivrosPersistencia();
    }

    public void adicionarLivro(Livro livro) {
        this.livros.add(livro);
        Persistencia.escreverTXT(
                livro.getId() + ";" +
                        livro.getAutor() + ";" +
                        livro.getTitulo() + ";" +
                        livro.getAnoPublicacao() + ";" +
                        livro.getDisponivel()
        );
    }

    public void adicionarLivro(String autor, String titulo, int anoPublicacao) {
        int id = this.proximoId();
        Livro livro = new Livro(id, autor, titulo, anoPublicacao);
        this.livros.add(livro);

        Persistencia.escreverTXT(
                livro.getId() + ";" +
                        livro.getAutor() + ";" +
                        livro.getTitulo() + ";" +
                        livro.getAnoPublicacao() + ";" +
                        livro.getDisponivel()
        );
    }

    public void excluirLivro(String titulo) {
        String tituloBuscado = titulo.trim();
        for (int i = 0; i < this.livros.size(); i++) {
            Livro livro = this.livros.get(i);
            if (livro.getTitulo().equalsIgnoreCase(tituloBuscado)) {
                this.livros.remove(i);
                System.out.println("Livro excluído: " + livro.getTitulo());
                Persistencia.ReescreverTXT(this.getLivros());
                return;
            }
        }
        System.out.println("Livro não encontrado: " + tituloBuscado);

    }

    public void emprestarLivro(String titulo, Usuario usuario) {
        String tituloBuscado = titulo.trim();
        for (Livro livro : this.livros) {
            if (livro.getTitulo().equalsIgnoreCase(tituloBuscado) && livro.isDisponivel()) {
                livro.setDisponivel(false);
                System.out.println("Livro emprestado: " + livro.getTitulo());
                Persistencia.ReescreverTXT(this.getLivros());
                Emprestimo emprestimo = new Emprestimo(proximoIdEmprestimo(), usuario.getId(), livro.getId());
                this.getEmprestimos().add(emprestimo);
                EmprestimoDB.reescreverTXT(this.getEmprestimos());
                return;
            }
        }
        System.out.println("Livro não disponível para empréstimo: " + tituloBuscado);

    }

    public void devolverLivro(String titulo, Usuario usuario) {
        String tituloBuscado = titulo.trim();

        for (Livro livro : this.livros) {
            if (livro.getTitulo().equalsIgnoreCase(tituloBuscado) && !livro.isDisponivel()) {
                boolean encontrou = false;

                for (Emprestimo emprestimo:this.getEmprestimos()){
                    if(emprestimo.getIdLivro() == livro.getId() && emprestimo.getIdUsuario() == usuario.getId()) {
                        this.emprestimos.remove(emprestimo);
                        EmprestimoDB.reescreverTXT(this.getEmprestimos());

                        encontrou = true;
                        break;
                    }
                    if (!encontrou) {
                        System.out.println("Este livro não está em sua posse para ser devolvido!!");
                        return;
                    }
                }
                livro.setDisponivel(true);
                System.out.println("Livro devolvido: " + livro.getTitulo());
                Persistencia.ReescreverTXT(this.getLivros());
                return;
            }
        }
        System.out.println("Livro não encontrado ou já disponível: " + tituloBuscado);
    }

    public void listarLivros() {
        System.out.println("Lista de livros na biblioteca:");
        for (Livro livro : this.livros) {
            System.out.println(livro);
            System.out.println("---------------------------");
        }
    }

    public void buscarLivroTitulo(String titulo) {
        boolean encontrado = false;
        for (Livro livro:this.livros) {
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())){
                System.out.println(livro);
                encontrado = true;
            }
        }
        if (!encontrado) {
        System.out.println("Livro não encontrado: " + titulo);
        }
    }

    public void buscarLivroAutor(String autor) {
        boolean encontrado = false;
        for (Livro livro : this.livros) {
            if (livro.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                System.out.println(livro);
                encontrado = true;
            }
        }
        if (!encontrado) {
        System.out.println("Autor não encontrado: " + autor);
        }
    }

    public void buscarLivroAno(int ano) {
        boolean encontrado = false;
        for (Livro livro:this.livros) {
            if (livro.getAnoPublicacao() == ano) {
                System.out.println(livro);
                encontrado = true;
            }
        }
        if (!encontrado){
        System.out.println("Ano de publicação não encontrado: " + ano);
        }
    }


    public ArrayList<Usuario> getUsuarios(){
        return this.usuarios;
    }

    public void setUsuarios() {
        ArrayList<String> dados = UsuarioDB.lerTXT();
        for (String objeto:dados) {
            String[] atr = objeto.split(";");
            Usuario usuario = new Usuario(Integer.parseInt(atr[0]), atr[1]);
            usuarios.add(usuario);
        }

        this.usuarios = usuarios;
    }

    public Usuario criarUsuario() {
        System.out.println("Digite o nome: ");
        String nome = input.nextLine();

        Usuario usuario = new Usuario(proximoIdUser(), nome);
        this.getUsuarios().add(usuario);
        UsuarioDB.reescreverTXT(this.getUsuarios());
        return usuario;
    }

    public int proximoIdUser(){
        int maiorId = 0;
        for (Usuario usuario:getUsuarios()) {
            if (usuario.getId() > maiorId) {
                maiorId = usuario.getId();
            }
        }
        return maiorId + 1;
    };


    public ArrayList<Emprestimo> getEmprestimos() {
        return this.emprestimos;
    }

    public  int proximoIdEmprestimo(){
        int maiorId = 0;
        for (Emprestimo emprestimo:getEmprestimos()) {
            if (emprestimo.getId() > maiorId) {
                maiorId = emprestimo.getId();
            }
        }
        return maiorId + 1;
    }

    public void setEmprestimos() {
        this.emprestimos = EmprestimoDB.carregarEmprestimos();
    }
}
