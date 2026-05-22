package com.techlab.articulo;

import java.util.Scanner;
import com.techlab.articulo.menu.MenuArticulos;
import com.techlab.articulo.menu.MenuCategorias;
import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.repository.Repositorio;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1) Crear los repositorios genéricos necesarios
        Repositorio<Articulo> repoArticulos = new Repositorio<>();
        Repositorio<Categoria> repoCategorias = new Repositorio<>();

        // 2) Crear los dos menús pasándoles lo necesario por constructor
        MenuArticulos menuArticulos = new MenuArticulos(scanner, repoArticulos, repoCategorias);
        MenuCategorias menuCategorias = new MenuCategorias(scanner, repoCategorias, repoArticulos);

        // 3) Crear un menú principal interactivo
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n=======================================");
            System.out.println("    SISTEMA DE GESTIÓN DE TIENDA");
            System.out.println("=======================================");
            System.out.println("1 - Ir al menú de Artículos");
            System.out.println("2 - Ir al menú de Categorías");
            System.out.println("0 - Salir");
            System.out.println("=======================================");
            System.out.print("Elija una opción: ");

            try {
                String input = scanner.nextLine().trim();
                opcion = Integer.parseInt(input);

                switch (opcion) {
                    case 1:
                        menuArticulos.ejecutar();
                        break;
                    case 2:
                        menuCategorias.ejecutar();
                        break;
                    case 0:
                        System.out.println("Finalizando la aplicación. ¡Gracias por usar el sistema!");
                        break;
                    default:
                        System.out.println("Error: Opción inválida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, ingrese un número entero válido.");
            }
        }

        // 4) Cerrar correctamente el Scanner
        scanner.close();
    }
}
