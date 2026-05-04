package com.daniel.model.biblioteca;

public class Revista extends Material{

    private String numeroEdicion;
    private Tematica tematica;

    public Revista(String title, int publishDate, boolean available, String numEdicion, Tematica tematica) {

        super(title, publishDate, available);
        this.numeroEdicion = numEdicion;
        this.tematica = tematica;
    }

    public String getNumeroEdicion() {
        return numeroEdicion;
    }

    public Tematica getTematica() {
        return tematica;
    }

    @Override
    public String getTipo() {
        return "Revista";
    }
}
