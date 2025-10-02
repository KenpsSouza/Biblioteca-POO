package biblioteca;

// Interface que define métodos para empréstimo e devolução de itens
public interface DisponEmprestimo {
    // Realiza o empréstimo do item para um usuário
    boolean emprestar(Usuario u);
    // Realiza a devolução do item
    void devolver();
}