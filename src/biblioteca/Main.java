package biblioteca;

import java.util.Scanner;

// Classe principal que executa o sistema da biblioteca
public class Main {
    public static void main(String[] args) {
        // Cria uma instância da biblioteca
        Biblioteca biblioteca = new Biblioteca();
        // Inicializa livros padrão na biblioteca
        biblioteca.inicializarLivros();
        Scanner sc = new Scanner(System.in);
        // Loop principal do menu
        while (true) {
            // Exibe o menu de opções
            System.out.println("\n--- Biblioteca ---");
            System.out.println("1. Adicionar Aluno");
            System.out.println("2. Adicionar Professor");
            System.out.println("3. Adicionar Livro");
            System.out.println("4. Emprestar Livro");
            System.out.println("5. Devolver Livro");
            System.out.println("6. Listar Livros");
            System.out.println("7. Listar Alunos");
            System.out.println("8. Listar Professores");
            System.out.println("9. Listar Livros Emprestados");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            int op = sc.nextInt();
            sc.nextLine();
            if (op == 0) break; // Sai do sistema
            switch (op) {
                case 1:
                    // Adiciona um novo aluno
                    System.out.print("ID: ");
                    String idAluno = sc.nextLine();
                    System.out.print("Nome: ");
                    String nomeAluno = sc.nextLine();
                    System.out.print("Email: ");
                    String emailAluno = sc.nextLine();
                    biblioteca.adicionarUsuario(new Aluno(idAluno, nomeAluno, emailAluno));
                    System.out.println("Aluno adicionado!");
                    break;
                case 2:
                    // Adiciona um novo professor
                    System.out.print("ID: ");
                    String idProfessor = sc.nextLine();
                    System.out.print("Nome: ");
                    String nomeProfessor = sc.nextLine();
                    System.out.print("Email: ");
                    String emailProfessor = sc.nextLine();
                    biblioteca.adicionarUsuario(new Professor(idProfessor, nomeProfessor, emailProfessor));
                    System.out.println("Professor adicionado!");
                    break;
                case 3:
                    // Adiciona um novo livro
                    System.out.print("Código: ");
                    String codLivro = sc.nextLine();
                    System.out.print("Título: ");
                    String titLivro = sc.nextLine();
                    System.out.print("Autor: ");
                    String autLivro = sc.nextLine();
                    biblioteca.adicionarLivro(new Livro(codLivro, titLivro, autLivro));
                    System.out.println("Livro adicionado!");
                    break;
                case 4:
                    // Realiza o empréstimo de um livro
                    System.out.print("ID do usuário: ");
                    String idEmprest = sc.nextLine();
                    System.out.print("Código do livro: ");
                    String codEmprest = sc.nextLine();
                    if (biblioteca.emprestarLivro(idEmprest, codEmprest)) {
                        System.out.println("Livro emprestado!");
                    } else {
                        System.out.println("Não foi possível emprestar.");
                    }
                    break;
                case 5:
                    // Realiza a devolução de um livro
                    System.out.print("ID do usuário: ");
                    String idDevolver = sc.nextLine();
                    System.out.print("Código do livro: ");
                    String codDevolver = sc.nextLine();
                    Usuario usuario = null;
                    // Busca usuário
                    try {
                        java.lang.reflect.Method m = biblioteca.getClass().getDeclaredMethod("buscarUsuarioPorId", String.class);
                        m.setAccessible(true);
                        usuario = (Usuario) m.invoke(biblioteca, idDevolver);
                    } catch (Exception e) {
                        System.out.println("Usuário não encontrado.");
                    }
                    if (usuario != null && biblioteca.devolverLivro(usuario, codDevolver)) {
                        System.out.println("Livro devolvido!");
                    } else {
                        System.out.println("Não foi possível devolver.");
                    }
                    break;
                case 6:
                    // Lista todos os livros cadastrados
                    biblioteca.listarLivros();
                    break;
                case 7:
                    // Lista todos os alunos cadastrados
                    biblioteca.listarAlunos();
                    break;
                case 8:
                    // Lista todos os professores cadastrados
                    biblioteca.listarProfessores();
                    break;
                case 9:
                    // Lista todos os livros emprestados e quem pegou emprestado
                    biblioteca.listarLivrosEmprestados();
                    break;
                default:
                    // Opção inválida
                    System.out.println("Opção inválida!");
            }
        }
        sc.close(); 
        System.out.println("Sistema encerrado.");
    }
}