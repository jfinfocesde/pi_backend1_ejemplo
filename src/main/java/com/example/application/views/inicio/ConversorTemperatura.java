package com.example.application.views.inicio;

/**
 * Conversor de temperatura (Celsius a Fahrenheit).
 * Implementa HERENCIA extendiendo la clase Conversor.
 */
public class ConversorTemperatura extends Conversor {
    
    public ConversorTemperatura() {
        super("Temperatura", "°C", "°F");
    }
    
    /**
     * POLIMORFISMO: Implementación específica del método abstracto convertir.
     * Convierte de Celsius a Fahrenheit.
     */
    @Override
    public double convertir(double celsius) {
        if (!esValorValido(celsius)) {
            throw new IllegalArgumentException("Valor de temperatura inválido");
        }
        
        // Validación específica para temperatura
        if (celsius < -273.15) {
            throw new IllegalArgumentException("La temperatura no puede ser menor al cero absoluto (-273.15°C)");
        }
        
        return (celsius * 9.0 / 5.0) + 32.0;
    }
    
    /**
     * POLIMORFISMO: Sobrescribe el método de la clase padre para dar información específica.
     */
    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + " (Fórmula: °F = °C × 9/5 + 32)";
    }
}