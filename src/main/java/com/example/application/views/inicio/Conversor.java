package com.example.application.views.inicio;

/**
 * Clase abstracta que define la estructura base para todos los conversores.
 * Implementa el pilar de ABSTRACCIÓN de POO.
 */
public abstract class Conversor {
    // ENCAPSULACIÓN: atributos privados
    private String nombre;
    private String unidadOrigen;
    private String unidadDestino;
    
    // Constructor
    public Conversor(String nombre, String unidadOrigen, String unidadDestino) {
        this.nombre = nombre;
        this.unidadOrigen = unidadOrigen;
        this.unidadDestino = unidadDestino;
    }
    
    // ENCAPSULACIÓN: métodos getter y setter
    public String getNombre() {
        return nombre;
    }
    
    public String getUnidadOrigen() {
        return unidadOrigen;
    }
    
    public String getUnidadDestino() {
        return unidadDestino;
    }
    
    // Método abstracto que debe ser implementado por las clases hijas
    // ABSTRACCIÓN: define el comportamiento sin implementación
    public abstract double convertir(double valor);
    
    // Método concreto que puede ser usado por todas las clases hijas
    public String obtenerDescripcion() {
        return "Conversor de " + unidadOrigen + " a " + unidadDestino;
    }
    
    // Método para validar entrada
    protected boolean esValorValido(double valor) {
        return !Double.isNaN(valor) && Double.isFinite(valor);
    }
}