package atividadepp.Models;

public class UsuarioBiblioteca extends Pessoa{

    private String instituicao;

    public UsuarioBiblioteca(String cpf, String nome, String email, String instituicao) {
        super(cpf,nome,email);
        this.instituicao = instituicao;
    }

    public String getInstituicao() {
        return instituicao;
    }
    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }
}
