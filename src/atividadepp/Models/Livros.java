package atividadepp.Models;

public class Livros {

    private String titulo;
    private String autor;
    private String editor;
    private int anoPublicacao;
    private int numeroPaginas;
    private String isbn;
    private String genero;
    private String sinopse;
    private String idioma;

    public Livros(String titulo, String autor, String editor, int anoPublicacao, int numeroPaginas, String isbn, String genero, String sinopse, String idioma) {
        this.titulo = titulo;
        this.autor = autor;
        this.editor = editor;
        this.anoPublicacao = anoPublicacao;
        this.numeroPaginas = numeroPaginas;
        this.isbn = isbn;
        this.genero = genero;
        this.sinopse = sinopse;
        this.idioma = idioma;
    }

    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public String getEditor() {
        return editor;
    }

    public String getIsbn() {
        return isbn;
    }
}
