package com.daniel.model.biblioteca;

public class Libro extends Material{

    private String autor;
    private String isbn;

    public Libro(String title, int publishDate, boolean available, String autor, String isbn) {
        super(title, publishDate, available);
        this.autor = autor;
        this.isbn = isbn;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public String getTipo() {
        return "Libro";
    }
}
