package com.daniel.repository;

import com.daniel.model.biblioteca.Libro;
import com.daniel.model.biblioteca.Material;
import com.daniel.model.biblioteca.Revista;
import com.daniel.model.biblioteca.Tematica;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BibliotecaTest {

    private Biblioteca biblioteca;
    private Libro libro1;
    private Libro libro2;
    private Revista revista1;

    @BeforeEach
    void setUp() {
        biblioteca = new Biblioteca();
        libro1 = new Libro("Cien años de soledad", 1967, true, "Gabriel García Márquez", "978-0307474728");
        libro2 = new Libro("El señor de los anillos", 1954, true, "J.R.R. Tolkien", "978-0618640157");
        revista1 = new Revista("National Geographic", 2021, true, "Vol. 239, No. 6", Tematica.CIENCIAS);

        biblioteca.agregarMaterial(libro1);
        biblioteca.agregarMaterial(libro2);
        biblioteca.agregarMaterial(revista1);
    }

    @Test
    void agregarMaterial() {
        assertEquals(3, biblioteca.getTodosLosMateriales().size());
    }

    @Test
    void eliminarMaterial() {
        biblioteca.eliminarMaterial(libro1.getId());
        assertEquals(2, biblioteca.getTodosLosMateriales().size());
        assertNull(biblioteca.buscarPorId(libro1.getId()));
    }

    @Test
    void buscarPorId() {
        Material encontrado = biblioteca.buscarPorId(libro2.getId());
        assertNotNull(encontrado);
        assertEquals("El señor de los anillos", encontrado.getTitle());
    }

    @Test
    void buscarPorTitulo() {
        List<Material> encontrados = biblioteca.buscarPorTitulo("Cien años de soledad");
        assertEquals(1, encontrados.size());
        assertEquals("Gabriel García Márquez", ((Libro) encontrados.get(0)).getAutor());
    }

    @Test
    void buscarPorAutor() {
        List<Libro> encontrados = biblioteca.buscarPorAutor("J.R.R. Tolkien");
        assertEquals(1, encontrados.size());
        assertEquals("El señor de los anillos", encontrados.get(0).getTitle());
    }

    @Test
    void buscarPorTipo() {
        List<Material> encontrados = biblioteca.buscarPorTipo("Revista");
        assertEquals(1, encontrados.size());
        assertEquals("National Geographic", encontrados.get(0).getTitle());
    }
}
