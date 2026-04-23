package atividadepp.View;

import atividadepp.Controller.EmprestimoControle;
import atividadepp.Controller.LivrosControle;
import atividadepp.Controller.SessaoControle;
import atividadepp.Controller.CargoControle;
import atividadepp.Interfaces.Autenticavel;
import atividadepp.Models.*;

import javax.swing.JOptionPane;

public class TelaMenu {

    private final SessaoControle sessaoControle;
    private final CargoControle cargoControle;
    private final LivrosControle livrosControle;
    private final EmprestimoControle emprestimoControle;

    private Autenticavel logado;

    public TelaMenu(SessaoControle sessaoControle, CargoControle cargoControle, LivrosControle livrosControle, EmprestimoControle emprestimoControle) {
        this.sessaoControle = sessaoControle;
        this.cargoControle = cargoControle;
        this.livrosControle = livrosControle;
        this.emprestimoControle = emprestimoControle;

        Cargos administrador = new Cargos("codigo01", "Administrador", "Cargo de administrador do sistema", 40);
        cargoControle.cadastrarCargo(administrador);
        Funcionario funcionarioAdm = new Funcionario("12345678900", "Administrador", "funcionario@example.com", administrador, "5000");
        funcionarioAdm.setSenha("admin123");
        sessaoControle.cadastrarPessoa(funcionarioAdm);
    }



    public void mostrarMenu() {
        while (true) {
            String opcao = JOptionPane.showInputDialog(null,
                    """
                    ===== BIBLIOTECA =====
                    1 - Login
                    2 - Menu Professor
                    3 - Menu Funcionário
                    0 - Sair
                    """,
                    "Menu",
                    JOptionPane.QUESTION_MESSAGE);

            if (opcao == null) return;

            switch (opcao) {
                case "1" -> telaLogin();
                case "2" -> menuProfessor();
                case "3" -> menuFuncionario();
                case "0" -> { return; }
                default -> JOptionPane.showMessageDialog(null, "Opção inválida!");
            }
        }
    }

    public void telaLogin() {
        String cpf = JOptionPane.showInputDialog(null, "CPF:");
        if (cpf == null) return;

        String senha = JOptionPane.showInputDialog(null, "Senha:");
        if (senha == null) return;

        Autenticavel usuario = sessaoControle.autenticar(cpf, senha);
        if (usuario == null) {
            JOptionPane.showMessageDialog(null, "CPF ou senha inválidos.");
            return;
        }

        this.logado = usuario;
        JOptionPane.showMessageDialog(null, "Login realizado!");
    }

    public void menuProfessor() {
        if (logado == null) {
            JOptionPane.showMessageDialog(null, "Você precisa fazer login primeiro.");
            return;
        }

        if (!(logado instanceof Professor)) {
            JOptionPane.showMessageDialog(null, "Acesso negado: você não está logado como Professor.");
            return;
        }

        while (true) {
            String opcao = JOptionPane.showInputDialog(null,
                    """
                    ===== MENU PROFESSOR =====
                    1 - Listar Acervo
                    2 - Fazer emprestimo de Livro
                    0 - Voltar
                    """,
                    "Professor",
                    JOptionPane.QUESTION_MESSAGE);

            if (opcao == null || opcao.equals("0")) return;

            switch (opcao) {
                case "1" -> {
                    String texto = livrosControle.listarLivros();

                    JOptionPane.showMessageDialog(null, texto);
                }
                default -> JOptionPane.showMessageDialog(null, "Opção inválida!");
            }
        }
    }

    public void menuFuncionario() {
        if (logado == null) {
            JOptionPane.showMessageDialog(null, "Você precisa fazer login primeiro.");
            return;
        }

        if (!(logado instanceof Funcionario)) {
            JOptionPane.showMessageDialog(null, "Acesso negado: você não está logado como Funcionário.");
            return;
        }

        int opcao = -1;

        while (opcao != 0) {
            String painelFunc = JOptionPane.showInputDialog(null,
                    """
                    ===== MENU FUNCIONÁRIO =====
                    1  - Listar acervo
                    2  - Cadastrar livro
                    3  - Consultar disponibilidade de livro
                    4  - Registrar empréstimo
                    5  - Registrar devolução
                    6  - Cadastrar funcionário
                    7  - Listar funcionários
                    8  - Cadastrar professor
                    9  - Listar professores
                    10 - Cadastrar aluno
                    11 - Listar alunos
                    12 - Cadastrar cargo
                    13 - Listar cargos
                    0  - Voltar
                    """,
                    "Menu Funcionário",
                    JOptionPane.QUESTION_MESSAGE);

            if (painelFunc == null) {
                JOptionPane.showMessageDialog(null, "Sessão Funcionário finalizada.");
                return;
            }

            opcao = Integer.parseInt(painelFunc);

            switch (opcao) {
                case 0 -> JOptionPane.showMessageDialog(null, "Saindo da sua conta...");

                case 1 -> ListarAcervo();
                case 2 -> cadastrarLivro();
                case 3 -> consultarDisponibilidadeLivro();

                case 4 -> registrarEmprestimo();
                case 5 -> registrarDevolucao();

                case 6 -> cadastrarFuncionarios();
                case 7 -> listarFuncionarios();

                case 8 -> cadastrarProfessor();
                case 9 -> listarProfessores();

                case 10 -> cadastrarAluno();
                case 11 -> listarAlunos();

                case 12 -> cadastrarCargo();
                case 13 -> listarCargos();


                default -> JOptionPane.showMessageDialog(null, "Opção inválida! Tente novamente.");
            }
        }
    }

    public void ListarAcervo() {
        String texto = livrosControle.listarLivros();
        if(texto == null){
            JOptionPane.showMessageDialog(null, "Nenhum livro cadastrado.");
            return;
        }
        JOptionPane.showMessageDialog(null, texto);
    }

    public void cadastrarLivro() {
        String titulo = JOptionPane.showInputDialog(null, "Título do livro:");
        if (titulo == null) return;

        String autor = JOptionPane.showInputDialog(null, "Autor do livro:");
        if (autor == null) return;

        String editor = JOptionPane.showInputDialog(null, "Editor(a) / Editora:");
        if (editor == null) return;

        String anoStr = JOptionPane.showInputDialog(null, "Ano de publicação (ex: 2020):");
        if (anoStr == null) return;

        int anoPublicacao;
        try {
            anoPublicacao = Integer.parseInt(anoStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ano de publicação inválido. Digite apenas números.");
            return;
        }

        String paginasStr = JOptionPane.showInputDialog(null, "Número de páginas (ex: 250):");
        if (paginasStr == null) return;

        int numeroPaginas;
        try {
            numeroPaginas = Integer.parseInt(paginasStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Número de páginas inválido. Digite apenas números.");
            return;
        }

        String isbn = JOptionPane.showInputDialog(null, "ISBN do livro:");
        if (isbn == null) return;

        if (livrosControle.buscarLivros(isbn) != null) {
            JOptionPane.showMessageDialog(null, "Erro: já existe um livro cadastrado com esse ISBN.");
            return;
        }

        String genero = JOptionPane.showInputDialog(null, "Gênero:");
        if (genero == null) return;

        String sinopse = JOptionPane.showInputDialog(null, "Sinopse:");
        if (sinopse == null) return;

        String idioma = JOptionPane.showInputDialog(null, "Idioma:");
        if (idioma == null) return;

        Livros livroCad = new Livros(
                titulo,
                autor,
                editor,
                anoPublicacao,
                numeroPaginas,
                isbn,
                genero,
                sinopse,
                idioma
        );

        boolean sucesso = livrosControle.cadastrarLivros(livroCad);
        if (sucesso) {
            JOptionPane.showMessageDialog(null, "Livro cadastrado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Erro: Livro com ISBN já cadastrado.");
        }
    }

    public void consultarDisponibilidadeLivro() {
        String isbn = JOptionPane.showInputDialog(null, "Digite o ISBN do livro para verificar disponibilidade:");
        if (isbn == null) return;

        boolean disponivel = emprestimoControle.disponibilidade(isbn);
        if (disponivel) {
            JOptionPane.showMessageDialog(null, "O livro está disponível para empréstimo.");
        } else {
            JOptionPane.showMessageDialog(null, "O livro não está disponível no momento.");
        }
    }

    public void registrarEmprestimo() {
        String isbn = JOptionPane.showInputDialog(null, "Digite o ISBN do livro para empréstimo:");
        if (isbn == null) return;

        String cpf = JOptionPane.showInputDialog(null, "Digite o CPF do usuário:");
        if (cpf == null) return;

        boolean sucesso = emprestimoControle.fazerEmprestimo(isbn, cpf);
        if (sucesso) {
            JOptionPane.showMessageDialog(null, "Empréstimo registrado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Erro ao registrar empréstimo. Verifique o ISBN e CPF.");
        }
    }

    public void registrarDevolucao() {
        String isbn = JOptionPane.showInputDialog(null, "Digite o ISBN do livro para devolução:");
        if (isbn == null) return;

        String cpf = JOptionPane.showInputDialog(null, "Digite o CPF do usuário:");
        if (cpf == null) return;

        boolean sucesso = emprestimoControle.devolverLivro(isbn, cpf);
        if (sucesso) {
            JOptionPane.showMessageDialog(null, "Devolução registrada com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Erro ao registrar devolução. Verifique o ISBN e CPF.");
        }
    }

    public void cadastrarFuncionarios() {
        String nome = JOptionPane.showInputDialog(null, "Nome do funcionário:");
        if (nome == null) return;

        String cpf = JOptionPane.showInputDialog(null, "CPF do funcionário:");
        if (cpf == null) return;

        String email = JOptionPane.showInputDialog(null, "Email do funcionário:");
        if (email == null) return;

        String cargoNome = JOptionPane.showInputDialog(null, "Cargo do funcionário:");
        if (cargoNome == null) return;

        Cargos cargo = cargoControle.buscarCargo(cargoNome);
        if (cargo == null) {
            JOptionPane.showMessageDialog(null, "Cargo não encontrado. Cadastre o cargo antes de cadastrar o funcionário.");
            return;
        }

        String salarioStr = JOptionPane.showInputDialog(null, "Salário do funcionário:");
        if (salarioStr == null) return;

        Funcionario funcionarioCad = new Funcionario(cpf, nome, email, cargo, salarioStr);

        boolean sucesso = sessaoControle.cadastrarPessoa(funcionarioCad);
        if (sucesso) {
            JOptionPane.showMessageDialog(null, "Funcionário cadastrado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Erro: Funcionário com CPF já cadastrado.");
        }
    }

    public void listarFuncionarios(){
        StringBuilder texto = new StringBuilder();
        for (Funcionario f : sessaoControle.getFuncionarios()) {
            texto.append("Nome: ").append(f.getNome()).append(", CPF: ").append(f.getCpf()).append(", Email: ").append(f.getEmail()).append(", Cargo: ").append(f.getCargo().getNome()).append(", Salário: ").append(f.getSalario()).append("\n");
        }
        if(texto.length() == 0){
            JOptionPane.showMessageDialog(null, "Nenhum funcionário cadastrado.");
            return;
        }
        JOptionPane.showMessageDialog(null, texto.toString());
    }

    public void cadastrarProfessor() {
        String nome = JOptionPane.showInputDialog(null, "Nome do professor:");
        if (nome == null) return;

        String cpf = JOptionPane.showInputDialog(null, "CPF do professor:");
        if (cpf == null) return;

        String email = JOptionPane.showInputDialog(null, "Email do professor:");
        if (email == null) return;

        String instituicao = JOptionPane.showInputDialog(null, "Instituição do professor:");
        if (instituicao == null) return;

        String titulacao = JOptionPane.showInputDialog(null, "Titulação do professor:");
        if (titulacao == null) return;

        Professor professorCad = new Professor(cpf, nome, email, instituicao, titulacao);

        boolean sucesso = sessaoControle.cadastrarPessoa(professorCad);
        if (sucesso) {
            JOptionPane.showMessageDialog(null, "Professor cadastrado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Erro: Professor com CPF já cadastrado.");
        }
    }

    public void listarProfessores() {
        StringBuilder texto = new StringBuilder("=== PROFESSORES ===\n");

        if (sessaoControle.getProfessores().isEmpty()) {
            texto.append("Nenhum professor cadastrado.\n");
            JOptionPane.showMessageDialog(null, texto.toString());
            return;
        }

        for (Professor p : sessaoControle.getProfessores()) {
            texto.append("Nome: ").append(p.getNome())
                    .append(" | CPF: ").append(p.getCpf())
                    .append(" | Senha: ").append(p.getSenha())
                    .append("\n");
        }

        JOptionPane.showMessageDialog(null, texto.toString());
    }

    public void cadastrarAluno() {
        String nome = JOptionPane.showInputDialog(null, "Nome do aluno:");
        if (nome == null) return;

        String cpf = JOptionPane.showInputDialog(null, "CPF do aluno:");
        if (cpf == null) return;

        String email = JOptionPane.showInputDialog(null, "Email do aluno:");
        if (email == null) return;

        String instituicao = JOptionPane.showInputDialog(null, "Instituição do aluno:");
        if (instituicao == null) return;

        String curso = JOptionPane.showInputDialog(null, "Curso do aluno:");
        if (curso == null) return;

        String notaStr = JOptionPane.showInputDialog(null, "Nota do ENEM (somente números):");
        if (notaStr == null) return;

        int notaEnem;
        try {
            notaEnem = Integer.parseInt(notaStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Nota do ENEM inválida. Digite apenas números.");
            return;
        }

        Aluno alunoCad = new Aluno(cpf, nome, email, instituicao, curso, notaEnem);

        boolean sucesso = sessaoControle.cadastrarPessoa(alunoCad);
        if (sucesso) {
            JOptionPane.showMessageDialog(null, "Aluno cadastrado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Erro: já existe uma pessoa cadastrada com esse CPF.");
        }
    }

    public void listarAlunos() {
        StringBuilder texto = new StringBuilder("=== ALUNOS ===\n");

        if (sessaoControle.getAlunos().isEmpty()) {
            texto.append("Nenhum aluno cadastrado.\n");
            JOptionPane.showMessageDialog(null, texto.toString());
            return;
        }

        for (Aluno a : sessaoControle.getAlunos()) {
            texto.append("Nome: ").append(a.getNome())
                    .append(" | CPF: ").append(a.getCpf())
                    .append(" | Curso: ").append(a.getCurso())
                    .append(" | Nota ENEM: ").append(a.getNotaEnem())
                    .append("\n");
        }

        JOptionPane.showMessageDialog(null, texto.toString());
    }

    public void cadastrarCargo() {
        String nome = JOptionPane.showInputDialog(null, "Nome do cargo:");
        if (nome == null) return;

        String descricao = JOptionPane.showInputDialog(null, "Descrição do cargo:");
        if (descricao == null) return;

        String cargaHorariaStr = JOptionPane.showInputDialog(null, "Carga horária semanal do cargo:");
        if (cargaHorariaStr == null) return;

        int cargaHoraria;
        try {
            cargaHoraria = Integer.parseInt(cargaHorariaStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Carga horária inválida. Digite apenas números.");
            return;
        }

        Cargos cargoCad = new Cargos("codigo" + (cargoControle.getCargos().size() + 1), nome, descricao, cargaHoraria);

        boolean sucesso = cargoControle.cadastrarCargo(cargoCad);
        if (sucesso) {
            JOptionPane.showMessageDialog(null, "Cargo cadastrado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Erro: Cargo com nome já cadastrado.");
        }
    }

    public void listarCargos() {
        StringBuilder texto = new StringBuilder("=== CARGOS ===\n");

        if (cargoControle.getCargos().isEmpty()) {
            texto.append("Nenhum cargo cadastrado.\n");
            JOptionPane.showMessageDialog(null, texto.toString());
            return;
        }

        for (Cargos c : cargoControle.getCargos()) {
            texto.append("Código: ").append(c.getCodigo())
                    .append(" | Nome: ").append(c.getNome())
                    .append(" | Descrição: ").append(c.getDescricao())
                    .append(" | Carga Horária: ").append(c.getCargaHoraria()).append("h/semana")
                    .append("\n");
        }

        JOptionPane.showMessageDialog(null, texto.toString());
    }





    public static void main(String[] args) {
        SessaoControle sessao = new SessaoControle();
        CargoControle cargos = new CargoControle();
        LivrosControle livros = new LivrosControle();

        EmprestimoControle emprestimos = new EmprestimoControle(sessao, livros);

        TelaMenu tela = new TelaMenu(sessao, cargos, livros, emprestimos);
        tela.mostrarMenu();
    }

}