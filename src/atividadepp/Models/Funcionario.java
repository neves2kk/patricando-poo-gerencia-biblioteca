package atividadepp.Models;

import atividadepp.Interfaces.Autenticavel;

public class Funcionario extends Pessoa implements Autenticavel {

    private Cargos cargo;
    private String salario;
    private String senha;

    public Funcionario(String cpf, String nome, String email, Cargos cargo, String salario) {
        super(cpf, nome, email);
        this.cargo = cargo;
        this.salario = salario;
    }


    public String getSalario() {
        return salario;
    }
    public Cargos getCargo() {
        return cargo;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public boolean autenticar(String senhaInformada) {
        return this.senha != null && this.senha.equals(senhaInformada);
    }
}
