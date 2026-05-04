package com.daniel.view;

import com.daniel.model.biblioteca.Libro;
import com.daniel.model.biblioteca.Material;
import com.daniel.model.biblioteca.Revista;
import com.daniel.model.biblioteca.Tematica;
import com.daniel.repository.Biblioteca;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);

        // Precarga de datos
        biblioteca.agregarMaterial(new Libro("Cien años de soledad", 1967, true, "Gabriel García Márquez", "978-0307474728"));
        biblioteca.agregarMaterial(new Libro("El señor de los anillos", 1954, true, "J.R.R. Tolkien", "978-0618640157"));
        biblioteca.agregarMaterial(new Revista("National Geographic", 2021, true, "Vol. 239, No. 6", Tematica.CIENCIAS));

        int opcion;
        do {
            System.out.println("\n--- Menú de la Biblioteca ---");
            System.out.println("1. Agregar material");
            System.out.println("2. Eliminar material por ID");
            System.out.println("3. Buscar material por ID");
            System.out.println("4. Buscar material por título");
            System.out.println("5. Buscar libro por autor");
            System.out.println("6. Buscar material por tipo");
            System.out.println("7. Listar todos los materiales");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea

            switch (opcion) {
                case 1:
                    // Lógica para agregar material (sin cambios)
                    break;
                case 2:
                    System.out.print("Ingrese el ID del material a eliminar: ");
                    int idEliminar = scanner.nextInt();
                    scanner.nextLine();
                    if (biblioteca.buscarPorId(idEliminar) != null) {
                        biblioteca.eliminarMaterial(idEliminar);
                        System.out.println("Material eliminado correctamente.");
                    } else {
                        System.out.println("No se encontró ningún material con ese ID.");
                    }
                    break;
                case 3:
                    System.out.print("Ingrese el ID a buscar: ");
                    int idBusqueda = scanner.nextInt();
                    scanner.nextLine();
                    Material materialPorId = biblioteca.buscarPorId(idBusqueda);
                    if (materialPorId != null) {
                        System.out.println("Material encontrado:");
                        System.out.println(materialPorId.mostrarInfo());
                    } else {
                        System.out.println("No se encontró ningún material con ese ID.");
                    }
                    break;
                case 4:
                    System.out.print("Ingrese el título a buscar: ");
                    String tituloBusqueda = scanner.nextLine();
                    List<Material> materialesPorTitulo = biblioteca.buscarPorTitulo(tituloBusqueda);
                    if (!materialesPorTitulo.isEmpty()) {
                        System.out.println("Materiales encontrados:");
                        materialesPorTitulo.forEach(m -> System.out.println(m.mostrarInfo() + "\n--------------------"));
                    } else {
                        System.out.println("No se encontraron materiales con ese título.");
                    }
                    break;
                case 5:
                    System.out.print("Ingrese el autor a buscar: ");
                    String autorBusqueda = scanner.nextLine();
                    List<Libro> librosPorAutor = biblioteca.buscarPorAutor(autorBusqueda);
                    if (!librosPorAutor.isEmpty()) {
                        System.out.println("Libros encontrados:");
                        librosPorAutor.forEach(l -> System.out.println(l.mostrarInfo() + "\n--------------------"));
                    } else {
                        System.out.println("No se encontraron libros de ese autor.");
                    }
                    break;
                case 6:
                    System.out.print("Ingrese el tipo a buscar (Libro, Revista): ");
                    String tipoBusqueda = scanner.nextLine();
                    List<Material> materialesPorTipo = biblioteca.buscarPorTipo(tipoBusqueda);
                    if (!materialesPorTipo.isEmpty()) {
                        System.out.println("Materiales encontrados:");
                        materialesPorTipo.forEach(m -> System.out.println(m.mostrarInfo() + "\n--------------------"));
                    } else {
                        System.out.println("No se encontraron materiales de ese tipo.");
                    }
                    break;
                case 7:
                    System.out.println("\n--- Listado de Materiales ---");
                    biblioteca.getTodosLosMateriales().forEach(m -> System.out.println(m.mostrarInfo() + "\n--------------------"));
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}
