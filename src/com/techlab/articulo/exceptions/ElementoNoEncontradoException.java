package com.techlab.articulo.exceptions;

/**
 * Excepción lanzada cuando se realiza una búsqueda de categoría o artículo por código y este no existe.
 */
public class ElementoNoEncontradoException extends Exception {

    public ElementoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
