package atividadepp.Controller;

import atividadepp.Interfaces.Autenticavel;
import atividadepp.Models.Aluno;
import atividadepp.Models.Funcionario;
import atividadepp.Models.Professor;
import atividadepp.Models.Pessoa;
import java.util.ArrayList;
import java.util.List;
import java.security.SecureRandom;

public class SessaoControle {

    private List<Pessoa> pessoas = new ArrayList<>();

    private static final SecureRandom random = new SecureRandom();

    private static String gerarSenha4Digitos() {
        int n = 1000 + random.nextInt(9000);
        return String.valueOf(n);
    }

    public Pessoa buscarPessoa(String cpf){
        for(Pessoa p : pessoas){
            if(p.getCpf().equals(cpf)){
                return p;
            }
        }
        return null;
    }

    public boolean cadastrarPessoa(Pessoa pessoa){
        Pessoa p = buscarPessoa(pessoa.getCpf());
        if(p != null) {
            return false;
        }
        if(pessoa instanceof Professor){
            ((Professor)pessoa).setSenha(gerarSenha4Digitos());

        }

        if(pessoa instanceof Funcionario){
        }

        if(pessoa instanceof Aluno){

        }

        pessoas.add(pessoa);
        return true;
    }

    public ArrayList<Funcionario> getFuncionarios() {
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        for (Pessoa p : pessoas) {
            if (p instanceof Funcionario) {
                funcionarios.add((Funcionario) p);
            }
        }
        return funcionarios;
    }

    public ArrayList<Professor> getProfessores() {
        ArrayList<Professor> professores = new ArrayList<>();
        for (Pessoa p : pessoas) {
            if (p instanceof Professor) {
                professores.add((Professor) p);
            }
        }
        return professores;
    }

    public ArrayList<Aluno> getAlunos() {
        ArrayList<Aluno> alunos = new ArrayList<>();
        for (Pessoa p : pessoas) {
            if (p instanceof Aluno) {
                alunos.add((Aluno) p);
            }
        }
        return alunos;
    }

    public Autenticavel autenticar(String cpf, String senha) {
        Pessoa p = buscarPessoa(cpf);
        if (p == null) return null;

        if (!(p instanceof Autenticavel a)) return null;
        return a.autenticar(senha) ? a : null;
    }

}