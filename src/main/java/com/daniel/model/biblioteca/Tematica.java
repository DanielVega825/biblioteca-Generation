package com.daniel.model.biblioteca;

public enum Tematica {
    TECNOLOGIA("Tenología"),
    CIENCIAS("Ciencias"),
    ARTE("Artes");

    private String tematica;

    Tematica(String tematica) {
        this.tematica = tematica;
    }

    public String getTematica() {
        return tematica;
    }
}
