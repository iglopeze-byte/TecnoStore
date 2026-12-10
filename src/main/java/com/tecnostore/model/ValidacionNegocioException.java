package com.tecnostore.model;

// Excepción personalizada para controlar reglas de negocio y validaciones
public class ValidacionNegocioException extends Exception {
    public ValidacionNegocioException(String mensaje) {
        super(mensaje);
    }
}
