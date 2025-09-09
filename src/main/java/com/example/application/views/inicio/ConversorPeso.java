package com.example.application.views.inicio;

/**
 * Conversor de peso (Kilogramos a Libras).
 * Implementa HERENCIA extendiendo la clase Conversor.
 */
public class ConversorPeso extends Conversor {
    
    private static final double KG_A_LIBRAS = 2.20462;
    
    public ConversorPeso() {
        super("Peso", "kg", "libras");
    }
    
    /**
     * POLIMORFISMO: Implementación específica del método abstracto convertir.
     * Convierte de kilogramos a libras.
     */
    @Override
    public double convertir(double kilogramos) {
        if (!esValorValido(kilogramos)) {
            throw new IllegalArgumentException("Valor de peso inválido");
        }
        
        if (kilogramos < 0) {
            throw new IllegalArgumentException("El peso no puede ser negativo");
        }
        
        return kilogramos * KG_A_LIBRAS;
    }
    
    /**
     * POLIMORFISMO: Sobrescribe el método de la clase padre.
     */
    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + " (1 kg = 2.20462 libras)";
    }
}