package com.example.application.views.inicio;

/**
 * Conversor de longitud (Metros a Pies).
 * Implementa HERENCIA extendiendo la clase Conversor.
 */
public class ConversorLongitud extends Conversor {
    
    private static final double METROS_A_PIES = 3.28084;
    
    public ConversorLongitud() {
        super("Longitud", "metros", "pies");
    }
    
    /**
     * POLIMORFISMO: Implementación específica del método abstracto convertir.
     * Convierte de metros a pies.
     */
    @Override
    public double convertir(double metros) {
        if (!esValorValido(metros)) {
            throw new IllegalArgumentException("Valor de longitud inválido");
        }
        
        if (metros < 0) {
            throw new IllegalArgumentException("La longitud no puede ser negativa");
        }
        
        return metros * METROS_A_PIES;
    }
    
    /**
     * POLIMORFISMO: Sobrescribe el método de la clase padre.
     */
    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + " (1 metro = 3.28084 pies)";
    }
}