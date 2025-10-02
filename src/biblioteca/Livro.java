package biblioteca;

// Classe que representa um livro na biblioteca
public class Livro implements DisponEmprestimo {
    // Código identificador do livro
    private String codigo;
    // Título do livro
    private String titulo;
    // Autor do livro
    private String autor;
    // Status do livro (DISPONÍVEL ou EMPRESTADO)
    private String status; 

    // Construtor da classe Livro
    public Livro(String codigo, String titulo, String autor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.status = "DISPONÍVEL";
    }

    // Retorna o código do livro
    public String getCodigo() {
        return codigo;
    }

    // Define o código do livro
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    // Retorna o título do livro
    public String getTitulo() {
        return titulo;
    }

    // Define o título do livro
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Retorna o autor do livro
    public String getAutor() {
        return autor;
    }

    // Define o autor do livro
    public void setAutor(String autor) {
        this.autor = autor;
    }

    // Retorna o status do livro
    public String getStatus() {
        return status;
    }

    // Define o status do livro
    public void setStatus(String status) {
        this.status = status;
    }

    // Realiza o empréstimo do livro, se estiver disponível
    @Override
    public boolean emprestar(Usuario usuario) {
        if ("DISPONÍVEL".equals(this.status)) {
            this.status = "EMPRESTADO";
            return true;
        }
        return false;
    }

    // Realiza a devolução do livro, tornando-o disponível novamente
    @Override
    public void devolver() {
        this.status = "DISPONÍVEL";
    }
}