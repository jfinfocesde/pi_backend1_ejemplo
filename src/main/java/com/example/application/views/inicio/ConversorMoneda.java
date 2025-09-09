package com.example.application.views.inicio;

/**
 * Conversor de moneda (Dólares USD a Euros EUR).
 * Implementa HERENCIA extendiendo la clase Conversor.
 */
public class ConversorMoneda extends Conversor {
    
    private static final double USD_A_EUR = 0.85; // Tasa de cambio aproximada
    
    public ConversorMoneda() {
        super("Moneda", "USD", "EUR");
    }
    
    /**
     * POLIMORFISMO: Implementación específica del método abstracto convertir.
     * Convierte de dólares estadounidenses a euros.
     */
    @Override
    public double convertir(double dolares) {
        if (!esValorValido(dolares)) {
            throw new IllegalArgumentException("Valor de moneda inválido");
        }
        
        if (dolares < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }
        
        return dolares * USD_A_EUR;
    }
    
    /**
     * POLIMORFISMO: Sobrescribe el método de la clase padre.
     */
    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + " (Tasa: 1 USD = 0.85 EUR aprox.)";
    }
}