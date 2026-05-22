package com.techlab.articulo.menu;

import java.util.Scanner;
import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.ArticuloAlimenticio;
import com.techlab.articulo.model.ArticuloElectronico;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.repository.Repositorio;
import com.techlab.articulo.utils.Secuencias;
import com.techlab.articulo.utils.Validaciones;
import com.techlab.articulo.exceptions.ElementoNoEncontradoException;

/**
 * Clase que hereda de Menu y se encarga del CRUD de artículos.
 */
public class MenuArticulos extends Menu {

    private Repositorio<Articulo> repoArticulos;
    private Repositorio<Categoria> repoCategorias;

    public MenuArticulos(Scanner scanner, Repositorio<Articulo> repoArticulos, Repositorio<Categoria> repoCategorias) {
        super(scanner);
        this.repoArticulos = repoArticulos;
        this.repoCategorias = repoCategorias;
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\n--- MENÚ ARTÍCULOS ---");
        System.out.println("1 - Ingresar artículo");
        System.out.println("2 - Listar artículos");
        System.out.println("3 - Consultar artículo");
        System.out.println("4 - Modificar artículo");
        System.out.println("5 - Eliminar artículo");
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
                    ingresarArticulo();
                    break;
                case 2:
                    listarArticulos();
                    break;
                case 3:
                    consultarArticulo();
                    break;
                case 4:
                    modificarArticulo();
                    break;
                case 5:
                    eliminarArticulo();
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    private Articulo obtenerArticuloOException(int codigo) throws ElementoNoEncontradoException {
        Articulo art = repoArticulos.buscarPorCodigo(codigo);
        if (art == null) {
            throw new ElementoNoEncontradoException("No se encontró ningún artículo con el código " + codigo);
        }
        return art;
    }

    private void ingresarArticulo() {
        System.out.println("\n--- INGRESAR ARTÍCULO ---");

        // 1) Antes de crear un artículo, debe verificarse que existan categorías.
        if (repoCategorias.estaVacio()) {
            System.out.println("Error: No se pueden crear artículos si no existen categorías cargadas en el sistema.");
            return;
        }

        // 2) Preguntar qué tipo de artículo se quiere crear: electrónico o alimenticio
        System.out.println("Seleccione el tipo de artículo:");
        System.out.println("E - Electrónico");
        System.out.println("A - Alimenticio");
        String tipo;
        while (true) {
            tipo = leerTexto("Tipo (E/A): ").toUpperCase();
            if (tipo.equals("E") || tipo.equals("A")) {
                break;
            }
            System.out.println("Error: Opción inválida. Ingrese 'E' o 'A'.");
        }

        // 3) Pedir datos comunes
        String nombre = leerTexto("Nombre del artículo: ");

        double precio;
        while (true) {
            precio = leerDouble("Precio base: ");
            if (Validaciones.validarNoNegativo(precio)) {
                break;
            }
            System.out.println("Error: El precio no puede ser negativo.");
        }

        // Mostrar categorías cargadas
        System.out.println("Categorías disponibles:");
        for (Categoria cat : repoCategorias.listar()) {
            System.out.println("  " + cat);
        }

        Categoria categoriaAsociada = null;
        while (categoriaAsociada == null) {
            int codCat = leerEntero("Código de la categoría a asociar: ");
            categoriaAsociada = repoCategorias.buscarPorCodigo(codCat);
            if (categoriaAsociada == null) {
                System.out.println("Error: Categoría no encontrada. Seleccione un código de la lista.");
            }
        }

        // 4) Pedir específicos y crear instancia
        Articulo nuevoArticulo;
        int codigo = Secuencias.generarCodigoArticulo();

        if (tipo.equals("E")) {
            int garantia;
            while (true) {
                garantia = leerEntero("Garantía en meses: ");
                if (Validaciones.validarNoNegativo(garantia)) {
                    break;
                }
                System.out.println("Error: La garantía no puede ser negativa.");
            }
            nuevoArticulo = new ArticuloElectronico(codigo, nombre, precio, categoriaAsociada, garantia);
        } else {
            int diasVencimiento;
            while (true) {
                diasVencimiento = leerEntero("Días para el vencimiento: ");
                if (Validaciones.validarNoNegativo(diasVencimiento)) {
                    break;
                }
                System.out.println("Error: Los días de vencimiento no pueden ser negativos.");
            }
            nuevoArticulo = new ArticuloAlimenticio(codigo, nombre, precio, categoriaAsociada, diasVencimiento);
        }

        repoArticulos.agregar(nuevoArticulo);
        System.out.println("Artículo registrado con éxito. Código asignado: " + codigo);
    }

    private void listarArticulos() {
        System.out.println("\n--- LISTA DE ARTÍCULOS ---");
        if (repoArticulos.estaVacio()) {
            System.out.println("No hay artículos registrados.");
            return;
        }
        for (Articulo art : repoArticulos.listar()) {
            System.out.println(art);
        }
    }

    private void consultarArticulo() {
        System.out.println("\n--- CONSULTAR ARTÍCULO ---");
        int codigo = leerEntero("Código del artículo: ");
        try {
            Articulo art = obtenerArticuloOException(codigo);
            System.out.println("Datos del artículo:");
            System.out.println(art);
        } catch (ElementoNoEncontradoException e) {
            System.out.println("Error de búsqueda: " + e.getMessage());
        }
    }

    private void modificarArticulo() {
        System.out.println("\n--- MODIFICAR ARTÍCULO ---");
        int codigo = leerEntero("Código del artículo a modificar: ");
        try {
            Articulo art = obtenerArticuloOException(codigo);
            System.out.println("Artículo actual: " + art);
            System.out.print("Nuevo nombre (presione Enter para mantener actual): ");
            String nuevoNombre = scanner.nextLine().trim();
            if (!nuevoNombre.isEmpty()) {
                art.setNombre(nuevoNombre);
            }

            while (true) {
                System.out.print("Nuevo precio base (presione Enter para mantener actual): ");
                String lineaPrecio = scanner.nextLine().trim();
                if (lineaPrecio.isEmpty()) {
                    break;
                }
                try {
                    double nuevoPrecio = Double.parseDouble(lineaPrecio);
                    if (Validaciones.validarNoNegativo(nuevoPrecio)) {
                        art.setPrecio(nuevoPrecio);
                        break;
                    } else {
                        System.out.println("Error: El precio no puede ser negativo.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Por favor, ingrese un número decimal válido.");
                }
            }

            while (true) {
                System.out.print("Nuevo código de categoría (presione Enter para mantener actual): ");
                String lineaCat = scanner.nextLine().trim();
                if (lineaCat.isEmpty()) {
                    break;
                }
                try {
                    int codCat = Integer.parseInt(lineaCat);
                    Categoria cat = repoCategorias.buscarPorCodigo(codCat);
                    if (cat != null) {
                        art.setCategoria(cat);
                        break;
                    } else {
                        System.out.println("Error: Categoría no encontrada. Ingrese un código existente.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Por favor, ingrese un código entero válido.");
                }
            }

            if (art instanceof ArticuloElectronico) {
                ArticuloElectronico elec = (ArticuloElectronico) art;
                while (true) {
                    System.out.print("Nueva garantía en meses (presione Enter para mantener actual " + elec.getGarantiaMeses() + "): ");
                    String lineaGar = scanner.nextLine().trim();
                    if (lineaGar.isEmpty()) {
                        break;
                    }
                    try {
                        int nuevaGar = Integer.parseInt(lineaGar);
                        if (Validaciones.validarNoNegativo(nuevaGar)) {
                            elec.setGarantiaMeses(nuevaGar);
                            break;
                        } else {
                            System.out.println("Error: La garantía no puede ser negativa.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Ingrese un entero válido.");
                    }
                }
            } else if (art instanceof ArticuloAlimenticio) {
                ArticuloAlimenticio alim = (ArticuloAlimenticio) art;
                while (true) {
                    System.out.print("Nuevos días para vencimiento (presione Enter para mantener actual " + alim.getDiasParaVencimiento() + "): ");
                    String lineaVenc = scanner.nextLine().trim();
                    if (lineaVenc.isEmpty()) {
                        break;
                    }
                    try {
                        int nuevosDias = Integer.parseInt(lineaVenc);
                        if (Validaciones.validarNoNegativo(nuevosDias)) {
                            alim.setDiasParaVencimiento(nuevosDias);
                            break;
                        } else {
                            System.out.println("Error: Los días no pueden ser negativos.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Ingrese un entero válido.");
                    }
                }
            }

            System.out.println("Artículo modificado con éxito.");
        } catch (ElementoNoEncontradoException e) {
            System.out.println("Error de modificación: " + e.getMessage());
        }
    }

    private void eliminarArticulo() {
        System.out.println("\n--- ELIMINAR ARTÍCULO ---");
        int codigo = leerEntero("Código del artículo a eliminar: ");
        try {
            Articulo art = obtenerArticuloOException(codigo);
            System.out.println("Artículo a eliminar: " + art);
            if (leerSiNo("¿Está seguro de que desea eliminar este artículo?")) {
                repoArticulos.eliminar(art);
                System.out.println("Artículo eliminado con éxito.");
            } else {
                System.out.println("Operación cancelada.");
            }
        } catch (ElementoNoEncontradoException e) {
            System.out.println("Error de eliminación: " + e.getMessage());
        }
    }
}
