package atividadepp.Models;

public class Aluno extends UsuarioBiblioteca{

    private String curso;
    private int notaEnem;

    public Aluno(String cpf, String nome, String email, String instituicao, String curso, int notaEnem){
        super(cpf, nome, email, instituicao);
        this.curso = curso;
        this.notaEnem = notaEnem;
    }

    public String getCurso() {
        return curso;
    }
    public int getNotaEnem() {
        return notaEnem;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
    public void setNotaEnem(int notaEnem) {
        this.notaEnem = notaEnem;
    }
}