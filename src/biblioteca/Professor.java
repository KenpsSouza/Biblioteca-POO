package biblioteca;

// Classe que representa um professor, herda de Usuario
public class Professor extends Usuario {
    // Construtor da classe Professor
    public Professor(String id, String nome, String email) {
        super(id, nome, email);
    }

    // Retorna o limite de empréstimos para professor
    @Override
    public int getLimiteEmprestimos() {
        return 5;
    }
}