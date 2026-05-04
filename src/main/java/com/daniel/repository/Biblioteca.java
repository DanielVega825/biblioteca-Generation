package com.daniel.repository;

import com.daniel.model.biblioteca.Libro;
import com.daniel.model.biblioteca.Material;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Biblioteca {
    private Map<Integer, Material> materiales = new HashMap<>();

    public void agregarMaterial(Material material) {
        materiales.put(material.getId(), material);
    }

    public void eliminarMaterial(Integer id) {
        materiales.remove(id);
    }

    public Material buscarPorId(Integer id) {
        return materiales.get(id);
    }

    public List<Material> buscarPorTitulo(String titulo) {
        return materiales.values().stream()
                .filter(material -> material.getTitle().equalsIgnoreCase(titulo))
                .collect(Collectors.toList());
    }

    public List<Libro> buscarPorAutor(String autor) {
        return materiales.values().stream()
                .filter(material -> material instanceof Libro)
                .map(material -> (Libro) material)
                .filter(libro -> libro.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
    }

    public List<Material> buscarPorTipo(String tipo) {
        return materiales.values().stream()
                .filter(material -> material.getTipo().equalsIgnoreCase(tipo))
                .collect(Collectors.toList());
    }

    public List<Material> getTodosLosMateriales() {
        return new ArrayList<>(materiales.values());
    }
}
