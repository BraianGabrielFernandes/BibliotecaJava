package org.library.files;

import org.library.files.Data.LivroDAO;
import org.library.files.Models.Biblioteca;
import org.library.files.Models.Livro;
import org.library.files.Models.Usuario;

import java.io.File;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.setLivros();
        biblioteca.setUsuarios();
        biblioteca.setEmprestimos();

        menu(biblioteca);

    }

    public static void menu(Biblioteca biblioteca) throws SQLException {
        Usuario usuarioLogado;

        Scanner input = new Scanner(System.in);

        System.out.println("Bem-vindo à Biblioteca!");
        int indice = 0;
        while (true) {
            System.out.println("Escolha um usuário:");
            if (!biblioteca.getUsuarios().isEmpty()) {
                for (Usuario user : biblioteca.getUsuarios()) {
                    System.out.println(indice + ". " + biblioteca.getUsuarios().get(indice));
                    indice++;
                }
                System.out.println(indice + ". Criar usuário");
                int escolha = input.nextInt();
                if (escolha == biblioteca.getUsuarios().size()) {
                    usuarioLogado = biblioteca.criarUsuario();
                    break;
                }
                usuarioLogado = biblioteca.getUsuarios().get(escolha);
            } else {
                System.out.println("Sem usuários disponíveis, favor criar: ");
                usuarioLogado = biblioteca.criarUsuario();
            }
            break;
        }

        while (true) {
            System.out.println("Escolha uma opção:");
            System.out.println("1. Listar livros");
            System.out.println("2. Emprestar livro");
            System.out.println("3. Devolver livro");
            System.out.println("4. Buscar livro");
            System.out.println("5. Adicionar livro");
            System.out.println("6. Excluir livro");
            System.out.println("7. Sair");

            int opcao = input.nextInt();
            input.nextLine();
            switch (opcao) {
                case 1:
                    biblioteca.listarLivros();
                    break;
                case 2:
                    System.out.println("Digite o título do livro que deseja emprestar:");
                    String tituloEmprestimo = input.nextLine();
                    biblioteca.emprestarLivro(tituloEmprestimo, usuarioLogado);
                    break;
                case 3:
                    System.out.println("Digite o título do livro que deseja devolver:");
                    String tituloDevolucao = input.nextLine();
                    biblioteca.devolverLivro(tituloDevolucao, usuarioLogado);
                    break;
                case 4:
                    System.out.println("1. Buscar por título");
                    System.out.println("2. Buscar por autor");
                    System.out.println("3. Buscar por ano");
                    System.out.println("4. Voltar ao menu principal");
                    int subOpcao = input.nextInt();
                    input.nextLine();
                    switch (subOpcao) {
                        case 1:
                            System.out.println("Digite o título do livro que deseja buscar:");
                            String tituloBusca = input.nextLine();
                            biblioteca.buscarLivroTitulo(tituloBusca);
                            break;
                        case 2:
                            System.out.println("Digite o autor do livro que deseja buscar:");
                            String autorBusca = input.nextLine();
                            biblioteca.buscarLivroAutor(autorBusca);
                            break;
                        case 3:
                            System.out.println("Digite o ano do livro que deseja buscar:");
                            int anoBusca = input.nextInt();
                            input.nextLine();
                            biblioteca.buscarLivroAno(anoBusca);
                            break;
                        case 4:
                            break;
                        default:
                            System.out.println("Opção inválida. Tente novamente.");
                    }
                    break;
                case 5:
                    System.out.println("Digite o autor: ");
                    String autor = input.nextLine();
                    System.out.println("Digite o título: ");
                    String titulo = input.nextLine();
                    System.out.println("Digite o ano: ");
                    int ano = input.nextInt();
                    biblioteca.adicionarLivro(autor, titulo, ano);
                    break;
                case 6:
                    String livro = input.nextLine();
                    biblioteca.excluirLivro(livro);
                    break;
                case 7:
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}
