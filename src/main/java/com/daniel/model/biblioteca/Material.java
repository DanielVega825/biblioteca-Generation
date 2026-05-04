package com.daniel.model.biblioteca;


import java.time.Year;

public abstract class Material implements ICatalogable {
    private static int nextId = 1;
    private int id;
    private String title;
    private Year year;
    private boolean available;
    public Material(String title, int publishDate, boolean available) {
        this.id = nextId++;
        this.title = title;
        this.year = Year.of(publishDate);
        this.available = available;
    }

//Getters

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPublishDate() {
        return year.toString();
    }

    public String isAvailable() {
        if (available) {
            return "Disponible";
        } else {
            return "Prestado";
        }

    }

    //Setters


    public void setAvailable(boolean available) {
        this.available = available;
    }

    //Metodo Abstracto
    public abstract String getTipo();


    //Interfaz
    @Override
    public String getCodigo() {
        return String.valueOf(this.getId());
    }

    //Metodo concreto
    public String mostrarInfo() {
        return "Tipo: " +  this.getTipo() +
                "\nTitulo: " +  this.getTitle() +
                "\nAnio de Publicación: " + this.getPublishDate() +
                "\nEstado: " + this.isAvailable();
    }
}
