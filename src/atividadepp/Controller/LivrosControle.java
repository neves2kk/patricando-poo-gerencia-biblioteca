package atividadepp.Controller;

import atividadepp.Models.Livros;


import java.util.ArrayList;
import java.util.List;

public class LivrosControle {

    private List<Livros> livros = new ArrayList<>();

    public Livros buscarLivros(String isbn){
        for(Livros l : livros) {
            if(isbn.equals(l.getIsbn())) {
                return l;
            }
        }
        return null;
    }

    public boolean cadastrarLivros(Livros livro){
        Livros l = buscarLivros(livro.getIsbn());
        if(l != null) {
            return false;
        }
        livros.add(livro);
        return true;
    }

    public ArrayList<Livros> getLivros() {
        return new ArrayList<>(livros);
    }

    public String listarLivros() {
        if (livros.isEmpty()) {
            return "Nenhum livro cadastrado.";
        }

        StringBuilder sb = new StringBuilder("=== LIVROS CADASTRADOS ===\n");
        for (Livros l : livros) {
            sb.append("Título: ").append(l.getTitulo())
                    .append(" | Autor: ").append(l.getAutor())
                    .append("\n");
        }
        return sb.toString();
    }
}
