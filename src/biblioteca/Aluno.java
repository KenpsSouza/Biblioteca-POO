package biblioteca;

// Classe que representa um aluno, herda de Usuario
public class Aluno extends Usuario {
    // Construtor da classe Aluno
    public Aluno(String id, String nome, String email) {
        super(id, nome, email);
    }

    // Retorna o limite de empréstimos para aluno
    @Override
    public int getLimiteEmprestimos() {
        return 2;
    }
}