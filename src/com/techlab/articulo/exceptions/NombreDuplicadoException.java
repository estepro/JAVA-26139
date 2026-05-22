package com.techlab.articulo.exceptions;

/**
 * Excepción lanzada cuando se intenta registrar una categoría con un nombre que ya existe.
 */
public class NombreDuplicadoException extends Exception {
    
    public NombreDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
