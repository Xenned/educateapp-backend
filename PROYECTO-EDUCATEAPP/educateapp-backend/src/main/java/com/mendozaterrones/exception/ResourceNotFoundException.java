package com.mendozaterrones.exception;

// Excepción personalizada cuando no existe un registro
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String mensaje) {
        super(mensaje);
    }
}