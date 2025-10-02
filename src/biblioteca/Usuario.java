package biblioteca;

// Classe abstrata que representa um usuário da biblioteca
public abstract class Usuario {
    // Identificador único do usuário
    protected String id;
    // Nome do usuário
    protected String nome;
    // Email do usuário
    protected String email;

    // Construtor da classe Usuario
    public Usuario(String id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // Retorna o ID do usuário
    public String getId() {
        return id;
    }

    // Retorna o nome do usuário
    public String getNome() {
        return nome;
    }

    // Retorna o email do usuário
    public String getEmail() {
        return email;
    }

    // Método abstrato que define o limite de empréstimos do usuário
    public abstract int getLimiteEmprestimos();
}