package atividadepp.Models;

import atividadepp.Interfaces.Autenticavel;

public class Professor extends UsuarioBiblioteca implements Autenticavel {

    private String titulacao;
    private String senha;

    public Professor(String nome, String cpf, String email, String instituicao, String titulacao) {
        super(nome, cpf, email, instituicao);
        this.titulacao = titulacao;
    }


    public String getTitulacao() {
        return titulacao;
    }
    public void setTitulacao(String titulacao) {
        this.titulacao = titulacao;
    }

    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public boolean autenticar(String senhaInformada) {
        return this.senha != null && this.senha.equals(senhaInformada);
    }
}
