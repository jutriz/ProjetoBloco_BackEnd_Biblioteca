package modelo;

import java.util.ArrayList;
import java.util.List;

public class Livro {

    private String titulo;
    private String autor;
    private String isbn;
    private List<Exemplar> exemplares;

    public Livro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.exemplares = new ArrayList<>();
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void adicionarExemplar(Exemplar exemplar) {
        exemplares.add(exemplar);
    }

    public boolean consultarDisponibilidade() {
        for (Exemplar exemplar : exemplares) {
            if (exemplar.verificarDisponibilidade()) {
                return true;
            }
        }

        return false;
    }
}