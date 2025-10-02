package biblioteca;

import java.time.LocalDate;

// Classe que representa um empréstimo de livro na biblioteca
public class Emprestimo {
    // Livro emprestado
    private Livro livro;
    // Usuário que realizou o empréstimo
    private Usuario usuario;
    // Data em que o empréstimo foi realizado
    private LocalDate dataEmprestimo;
    // Data prevista para devolução do livro
    private LocalDate dataPrevistaDevolucao;

    // Construtor da classe Emprestimo
    public Emprestimo(Livro livro, Usuario usuario, LocalDate dataEmprestimo, LocalDate dataPrevistaDevolucao) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    // Retorna o livro emprestado
    public Livro getLivro() {
        return livro;
    }

    // Retorna o usuário que realizou o empréstimo
    public Usuario getUsuario() {
        return usuario;
    }

    // Retorna a data do empréstimo
    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    // Retorna a data prevista para devolução
    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }
}