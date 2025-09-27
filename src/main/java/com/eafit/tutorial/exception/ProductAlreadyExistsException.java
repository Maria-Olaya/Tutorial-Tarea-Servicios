package com.eafit.tutorial.exception;

/**
 * Excepción lanzada cuando se intenta crear un producto que ya existe
 */
public class ProductAlreadyExistsException extends RuntimeException {

    // Constructor genérico con un mensaje personalizado
    public ProductAlreadyExistsException(String message) {
        super(message);
    }

    // Constructor para encadenar otra excepción como causa
    public ProductAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }

    // Constructor específico para indicar el nombre del producto duplicado
    // Le agregamos un segundo parámetro "boolean byName" solo para diferenciar la firma
    public ProductAlreadyExistsException(String productName, boolean byName) {
        super("Ya existe un producto con el nombre: " + productName);
    }
}
