package org.library.files.Models;
import org.library.files.Data.EmprestimoDAO;
import org.library.files.Data.LivroDAO;
import org.library.files.Data.UsuarioDAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {
    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();
    Scanner input = new Scanner(System.in);

    public ArrayList<Livro> getLivros() {
        return this.livros;
    }

    public void setLivros() throws SQLException {
        this.livros = LivroDAO.carregarLivros();
    }

    public void adicionarLivro(Livro livro) {
        this.livros.add(livro);
    }

    public void adicionarLivro(String autor, String titulo, int anoPublicacao) {
        int id = LivroDAO.adicionarLivro(titulo, autor, anoPublicacao);
        Livro livro = new Livro(id, autor, titulo, anoPublicacao);
        this.livros.add(livro);
    }

    public void excluirLivro(String titulo) {
        String tituloBuscado = titulo.trim();
        if (!livros.isEmpty()){
        for (int i = 0; i < this.livros.size(); i++) {
            Livro livro = this.livros.get(i);
            if (livro.getTitulo().equalsIgnoreCase(tituloBuscado)) {
                this.livros.remove(i);
                System.out.println("Livro excluído: " + livro.getTitulo());
                LivroDAO.excluirLivro(livro);
                return;
            }
        }
        }
        System.out.println("Livro não encontrado: " + tituloBuscado);

    }

    public void emprestarLivro(String titulo, Usuario usuario) throws SQLException {
        String tituloBuscado = titulo.trim();
        for (Livro livro : this.livros) {
            if (livro.getTitulo().equalsIgnoreCase(tituloBuscado) && livro.isDisponivel()) {
                livro.setDisponivel(false);
                int id = EmprestimoDAO.criarEmprestimo(livro.getId(), usuario.getId());
                LivroDAO.emprestarLivro(livro);
                System.out.println("Livro emprestado: " + livro.getTitulo());
                Emprestimo emprestimo = new Emprestimo(id, usuario.getId(), livro.getId());
                this.getEmprestimos().add(emprestimo);
                return;
            }
        }
        System.out.println("Livro não disponível para empréstimo: " + tituloBuscado);

    }

    public void devolverLivro(String titulo, Usuario usuario) throws SQLException {
        String tituloBuscado = titulo.trim();

        for (Livro livro : this.livros) {
            if (livro.getTitulo().equalsIgnoreCase(tituloBuscado) && !livro.isDisponivel()) {
                boolean encontrou = false;

                for (Emprestimo emprestimo:this.getEmprestimos()){
                    if(emprestimo.getIdLivro() == livro.getId() && emprestimo.getIdUsuario() == usuario.getId()) {
                        this.emprestimos.remove(emprestimo);
                        EmprestimoDAO.removerEmprestimo(emprestimo);

                        encontrou = true;
                        break;
                    }
                }
                    if (!encontrou) {
                        System.out.println("Este livro não está em sua posse para ser devolvido!!");
                        return;
                    }
                }
                livro.setDisponivel(true);
                System.out.println("Livro devolvido: " + livro.getTitulo());
                LivroDAO.atualizarLivro(livro);
                return;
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

    public void setUsuarios() throws SQLException {
        this.usuarios = UsuarioDAO.carregarUsuarios();
    }

    public Usuario criarUsuario() {
        System.out.println("Digite o nome: ");
        String nome = input.nextLine();

        Usuario usuario = new Usuario(UsuarioDAO.criarUsuario(nome), nome);
        this.getUsuarios().add(usuario);
        return usuario;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return this.emprestimos;
    }

    public void setEmprestimos() {
        this.emprestimos = EmprestimoDAO.carregarEmprestimos();
        }
    }

