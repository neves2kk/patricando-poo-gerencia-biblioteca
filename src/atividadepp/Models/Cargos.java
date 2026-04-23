package atividadepp.Models;

public class Cargos {

    private String codigo;
    private String nome;
    private String descricao;
    private int cargaHoraria;

    public Cargos(String codigo, String nome, String descricao, int cargaHoraria) {
        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
        this.cargaHoraria = cargaHoraria;
    }

    public String getCodigo() {
        return codigo;
    }
    public String getNome() {
        return nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public int getCargaHoraria() {
        return cargaHoraria;
    }
}
