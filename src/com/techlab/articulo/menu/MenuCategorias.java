package com.techlab.articulo.menu;

import java.util.Scanner;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.repository.Repositorio;
import com.techlab.articulo.utils.Secuencias;
import com.techlab.articulo.exceptions.NombreDuplicadoException;
import com.techlab.articulo.exceptions.ElementoNoEncontradoException;

/**
 * Clase que hereda de Menu y se encarga del CRUD de categorías.
 */
public class MenuCategorias extends Menu {

    private Repositorio<Categoria> repoCategorias;
    private Repositorio<Articulo> repoArticulos;

    public MenuCategorias(Scanner scanner, Repositorio<Categoria> repoCategorias, Repositorio<Articulo> repoArticulos) {
        super(scanner);
        this.repoCategorias = repoCategorias;
        this.repoArticulos = repoArticulos;
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\n--- MENÚ CATEGORÍAS ---");
        System.out.println("1 - Ingresar categoría");
        System.out.println("2 - Listar categorías");
        System.out.println("3 - Consultar categoría");
        System.out.println("4 - Modificar categoría");
        System.out.println("5 - Eliminar categoría");
        System.out.println("0 - Volver");
    }

    @Override
    public void ejecutar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elija una opción: ");
            switch (opcion) {
                case 1:
                    ingresarCategoria();
                    break;
                case 2:
                    listarCategorias();
                    break;
                case 3:
                    consultarCategoria();
                    break;
                case 4:
                    modificarCategoria();
                    break;
                case 5:
                    eliminarCategoria();
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    private void validarNombreCategoria(String nombre) throws NombreDuplicadoException {
        for (Categoria cat : repoCategorias.listar()) {
            if (cat.getNombre().equalsIgnoreCase(nombre)) {
                throw new NombreDuplicadoException("Ya existe una categoría con el nombre '" + nombre + "'.");
            }
        }
    }

    private Categoria obtenerCategoriaOException(int codigo) throws ElementoNoEncontradoException {
        Categoria cat = repoCategorias.buscarPorCodigo(codigo);
        if (cat == null) {
            throw new ElementoNoEncontradoException("No se encontró ninguna categoría con el código " + codigo);
        }
        return cat;
    }

    private void ingresarCategoria() {
        System.out.println("\n--- INGRESAR CATEGORÍA ---");
        String nombre = leerTexto("Nombre de la categoría: ");

        try {
            validarNombreCategoria(nombre);
            String descripcion = leerTexto("Descripción: ");
            int codigo = Secuencias.generarCodigoCategoria();
            Categoria nueva = new Categoria(codigo, nombre, descripcion);
            repoCategorias.agregar(nueva);
            System.out.println("Categoría agregada con éxito. Código asignado: " + codigo);
        } catch (NombreDuplicadoException e) {
            System.out.println("Error de negocio: " + e.getMessage());
        }
    }

    private void listarCategorias() {
        System.out.println("\n--- LISTA DE CATEGORÍAS ---");
        if (repoCategorias.estaVacio()) {
            System.out.println("No hay categorías registradas.");
            return;
        }
        for (Categoria cat : repoCategorias.listar()) {
            System.out.println(cat);
        }
    }

    private void consultarCategoria() {
        System.out.println("\n--- CONSULTAR CATEGORÍA ---");
        int codigo = leerEntero("Ingrese el código de la categoría: ");
        try {
            Categoria cat = obtenerCategoriaOException(codigo);
            System.out.println("Datos de la categoría:");
            System.out.println(cat);
        } catch (ElementoNoEncontradoException e) {
            System.out.println("Error de búsqueda: " + e.getMessage());
        }
    }

    private void modificarCategoria() {
        System.out.println("\n--- MODIFICAR CATEGORÍA ---");
        int codigo = leerEntero("Ingrese el código de la categoría a modificar: ");
        try {
            Categoria cat = obtenerCategoriaOException(codigo);
            System.out.println("Categoría actual: " + cat);
            
            System.out.print("Nuevo nombre (presione Enter para mantener actual): ");
            String nuevoNombre = scanner.nextLine().trim();
            if (!nuevoNombre.isEmpty()) {
                // Validar duplicado excluyendo la categoría actual
                for (Categoria c : repoCategorias.listar()) {
                    if (c.getCodigo() != codigo && c.getNombre().equalsIgnoreCase(nuevoNombre)) {
                        throw new NombreDuplicadoException("Ya existe otra categoría con el nombre '" + nuevoNombre + "'.");
                    }
                }
                cat.setNombre(nuevoNombre);
            }

            System.out.print("Nueva descripción (presione Enter para mantener actual): ");
            String nuevaDesc = scanner.nextLine().trim();
            if (!nuevaDesc.isEmpty()) {
                cat.setDescripcion(nuevaDesc);
            }

            System.out.println("Categoría modificada con éxito.");
        } catch (ElementoNoEncontradoException | NombreDuplicadoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void eliminarCategoria() {
        System.out.println("\n--- ELIMINAR CATEGORÍA ---");
        int codigo = leerEntero("Ingrese el código de la categoría a eliminar: ");
        try {
            Categoria cat = obtenerCategoriaOException(codigo);

            if (categoriaTieneArticulosAsociados(cat)) {
                System.out.println("Error: No se puede eliminar la categoría porque hay artículos asociados a ella.");
                return;
            }

            System.out.println("Categoría a eliminar: " + cat);
            if (leerSiNo("¿Está seguro de que desea eliminar esta categoría?")) {
                repoCategorias.eliminar(cat);
                System.out.println("Categoría eliminada con éxito.");
            } else {
                System.out.println("Operación cancelada.");
            }
        } catch (ElementoNoEncontradoException e) {
            System.out.println("Error de eliminación: " + e.getMessage());
        }
    }

    private boolean categoriaTieneArticulosAsociados(Categoria categoria) {
        for (Articulo art : repoArticulos.listar()) {
            if (art.getCategoria() != null && art.getCategoria().getCodigo() == categoria.getCodigo()) {
                return true;
            }
        }
        return false;
    }
}
