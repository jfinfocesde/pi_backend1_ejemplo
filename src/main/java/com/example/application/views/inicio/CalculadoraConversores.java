package com.example.application.views.inicio;

import java.util.ArrayList;
import java.util.List;

/**
 * Calculadora que maneja múltiples conversores.
 * Demuestra POLIMORFISMO al trabajar con diferentes tipos de conversores
 * a través de la clase base Conversor.
 */
public class CalculadoraConversores {
    
    // ENCAPSULACIÓN: Lista privada de conversores
    private List<Conversor> conversores;
    
    public CalculadoraConversores() {
        this.conversores = new ArrayList<>();
        inicializarConversores();
    }
    
    /**
     * ENCAPSULACIÓN: Método privado para inicializar los conversores.
     */
    private void inicializarConversores() {
        conversores.add(new ConversorTemperatura());
        conversores.add(new ConversorLongitud());
        conversores.add(new ConversorPeso());
        conversores.add(new ConversorMoneda());
    }
    
    /**
     * POLIMORFISMO: Método que trabaja con cualquier tipo de conversor
     * sin conocer su implementación específica.
     */
    public double realizarConversion(int indiceConversor, double valor) {
        if (indiceConversor < 0 || indiceConversor >= conversores.size()) {
            throw new IndexOutOfBoundsException("Índice de conversor inválido");
        }
        
        Conversor conversor = conversores.get(indiceConversor);
        return conversor.convertir(valor);
    }
    
    /**
     * Obtiene la lista de conversores disponibles.
     */
    public List<Conversor> getConversores() {
        return new ArrayList<>(conversores); // Retorna una copia para mantener encapsulación
    }
    
    /**
     * Obtiene un conversor específico por índice.
     */
    public Conversor getConversor(int indice) {
        if (indice < 0 || indice >= conversores.size()) {
            throw new IndexOutOfBoundsException("Índice de conversor inválido");
        }
        return conversores.get(indice);
    }
    
    /**
     * Obtiene el número total de conversores disponibles.
     */
    public int getCantidadConversores() {
        return conversores.size();
    }
}