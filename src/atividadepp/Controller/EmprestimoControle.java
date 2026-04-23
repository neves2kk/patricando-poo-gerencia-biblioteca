package atividadepp.Controller;

import atividadepp.Models.Aluno;
import atividadepp.Models.Emprestimos;
import atividadepp.Models.Pessoa;
import atividadepp.Models.Professor;

import java.util.ArrayList;

public class EmprestimoControle {
    private final ArrayList<Emprestimos> emprestimos;
    private final SessaoControle sessaoControle;
    private final LivrosControle livrosControle;

    public EmprestimoControle(SessaoControle sessaoControle, LivrosControle livrosControle) {
        this.sessaoControle = sessaoControle;
        this.livrosControle = livrosControle;
        emprestimos = new ArrayList<>();
    }

    public boolean fazerEmprestimo(String isbn, String cpf) {
        Pessoa pessoa=sessaoControle.buscarPessoa(cpf);

        if (livrosControle.buscarLivros(isbn) == null) return false;
        if (pessoa == null || !(pessoa instanceof Professor || pessoa instanceof Aluno)) return false;
        if(!disponibilidade(isbn)) return false;

        Emprestimos empNovo = new Emprestimos(cpf, isbn);
        emprestimos.add(empNovo);
        return true;
    }

    public boolean devolverLivro(String isbn, String cpf) {
        for(int i=0;i<emprestimos.size();i++) {
            Emprestimos emprestimo = emprestimos.get(i);

            if(isbn.equals(emprestimo.getIsbnLivro()) && cpf.equals(emprestimo.getCpfUsuario())) {
                emprestimos.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean disponibilidade(String isbn) {

        for(int i=0;i<emprestimos.size();i++) {
            Emprestimos emprestimo = emprestimos.get(i);

            if(isbn.equals(emprestimo.getIsbnLivro())) {
                return false;

            }
            System.out.println("Emprestimos size = " + emprestimos.size());
        }
        System.out.println("Emprestimos size = " + emprestimos.size());
        return true;


    }


}
