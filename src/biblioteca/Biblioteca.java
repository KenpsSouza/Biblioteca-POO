package biblioteca;

import java.util.*;
import java.time.LocalDate;

// Classe que representa a biblioteca e gerencia livros, usuários e empréstimos
public class Biblioteca {
    // Lista de livros cadastrados na biblioteca
    private List<Livro> livros = new ArrayList<>();
    // Lista de usuários cadastrados na biblioteca
    private List<Usuario> usuarios = new ArrayList<>();
    // Lista de empréstimos realizados
    private List<Emprestimo> emprestimos = new ArrayList<>();

    // Adiciona um livro à lista de livros
    public void adicionarLivro(Livro l) {
        livros.add(l);
    }

    // Adiciona um usuário à lista de usuários
    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    // Realiza o empréstimo de um livro para um usuário
    public boolean emprestarLivro(Usuario usuario, String codigo) {
        Livro livro = buscarLivroPorCodigo(codigo);
        // Verifica se o livro está disponível
        if (livro != null && livro.getStatus().equals("DISPONÍVEL")) {
            // Conta quantos empréstimos o usuário já possui
            long emprestimosAtuais = emprestimos.stream()
                .filter(emprest -> emprest.getUsuario().equals(usuario) && emprest.getLivro().getStatus().equals("EMPRESTADO"))
                .count();
            // Verifica se o usuário está dentro do limite de empréstimos
            if (emprestimosAtuais < usuario.getLimiteEmprestimos()) {
                // Realiza o empréstimo
                if (livro.emprestar(usuario)) {
                    LocalDate hoje = LocalDate.now();
                    LocalDate devolucao = hoje.plusDays(7);
                    emprestimos.add(new Emprestimo(livro, usuario, hoje, devolucao));
                    return true;
                }
            }
        }
        return false;
    }

    // Realiza o empréstimo de um livro usando o ID do usuário
    public boolean emprestarLivro(String idUsuario, String codigoLivro) {
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        if (usuario != null) {
            return emprestarLivro(usuario, codigoLivro);
        }
        return false;
    }

    // Realiza a devolução de um livro por um usuário
    public boolean devolverLivro(Usuario usuario, String codigo) {
        Livro livro = buscarLivroPorCodigo(codigo);
        // Verifica se o livro está emprestado
        if (livro != null && livro.getStatus().equals("EMPRESTADO")) {
            livro.devolver();
            // Remove o empréstimo da lista
            emprestimos.removeIf(e -> e.getUsuario().equals(usuario) && e.getLivro().equals(livro));
            return true;
        }
        return false;
    }

    // Lista todos os livros cadastrados na biblioteca
    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
        } else {
            System.out.println("\n--- Lista de Livros ---");
            for (Livro l : livros) {
                System.out.println("Código: " + l.getCodigo() + ", Título: " + l.getTitulo() + ", Autor: " + l.getAutor() + ", Status: " + l.getStatus());
            }
        }
    }

    // Adiciona alguns livros iniciais à biblioteca
    public void inicializarLivros() {
        livros.add(new Livro("L001", "Morte e Vida Severina", "João Cabral de Melo Neto"));
        livros.add(new Livro("L002", "O Cão Sem Plumas", "João Cabral de Melo Neto"));
        livros.add(new Livro("L003", "O Auto da Compadecida", "Ariano Suassuna"));
        livros.add(new Livro("L004", "A Pedra do Reino", "Ariano Suassuna"));
        livros.add(new Livro("L005", "A Hora da Estrela", "Clarice Lispector"));
        livros.add(new Livro("L006", "Perto do Coração Selvagem", "Clarice Lispector"));
        livros.add(new Livro("L007", "Dom Casmurro", "Machado de Assis"));
        livros.add(new Livro("L008", "Memórias Póstumas de Brás Cubas", "Machado de Assis"));
        livros.add(new Livro("L009", "Vidas Secas", "Graciliano Ramos"));
        livros.add(new Livro("L010", "São Bernardo", "Graciliano Ramos"));
    }

    // Busca um livro pelo código
    private Livro buscarLivroPorCodigo(String codigo) {
        for (Livro l : livros) {
            if (l.getCodigo().equals(codigo)) {
                return l;
            }
        }
        return null;
    }

    // Busca um usuário pelo ID
    private Usuario buscarUsuarioPorId(String id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId().equals(id)) {
                return usuario;
            }
        }
        return null;
    }

    // Lista todos os alunos cadastrados na biblioteca
    public void listarAlunos() {
        boolean encontrou = false;
        System.out.println("\n--- Lista de Alunos ---");
        for (Usuario u : usuarios) {
            if (u instanceof Aluno) {
                System.out.println("ID: " + u.getId() + ", Nome: " + u.getNome() + ", Email: " + u.getEmail());
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum aluno cadastrado.");
        }
    }

    // Lista todos os professores cadastrados na biblioteca
    public void listarProfessores() {
        boolean encontrou = false;
        System.out.println("\n--- Lista de Professores ---");
        for (Usuario u : usuarios) {
            if (u instanceof Professor) {
                System.out.println("ID: " + u.getId() + ", Nome: " + u.getNome() + ", Email: " + u.getEmail());
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum professor cadastrado.");
        }
    }

    // Lista todos os livros emprestados e quem pegou emprestado
    public void listarLivrosEmprestados() {
        boolean encontrou = false;
        System.out.println("\n--- Livros Emprestados ---");
        for (Emprestimo e : emprestimos) {
            if (e.getLivro().getStatus().equals("EMPRESTADO")) {
                System.out.println("Livro: " + e.getLivro().getTitulo() + " (Código: " + e.getLivro().getCodigo() + ") | Usuário: " + e.getUsuario().getNome() + " (ID: " + e.getUsuario().getId() + ")");
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum livro emprestado no momento.");
        }
    }
}