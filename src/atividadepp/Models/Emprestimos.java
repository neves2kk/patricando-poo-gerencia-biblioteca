package atividadepp.Models;

public class Emprestimos {
    private String cpfUsuario;
    private String isbnLivro;

    public Emprestimos(String cpfUsuario, String codigoLivro) {
        this.cpfUsuario = cpfUsuario;
        this.isbnLivro = codigoLivro;
    }

    public String getCpfUsuario() {
        return cpfUsuario;
    }
    public void setCpfUsuario(String cpfUsuario) {
        this.cpfUsuario = cpfUsuario;
    }
    public String getIsbnLivro() {
        return isbnLivro;
    }
    public void setIsbnLivro(String isbnLivro) {
        this.isbnLivro = isbnLivro;
    }
}
