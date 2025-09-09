# 🛠️ Implementación Paso a Paso

## Introducción

Este tutorial te guiará paso a paso para crear la aplicación Conversor Universal desde cero. Aprenderás a implementar cada componente siguiendo las mejores prácticas de POO.

## 📋 Prerrequisitos

- ✅ Java 21 o superior instalado
- ✅ IDE (IntelliJ IDEA, Eclipse, VS Code)
- ✅ Conocimientos básicos de Java
- ✅ Proyecto Vaadin Spring Boot creado

## 🎯 Plan de Implementación

### Orden de Desarrollo
1. **Clase abstracta base** (`Conversor`)
2. **Conversores específicos** (4 tipos)
3. **Calculadora gestora** (`CalculadoraConversores`)
4. **Interfaz de usuario** (`InicioView`)
5. **Pruebas y refinamiento**

---

## 📝 Paso 1: Crear la Clase Abstracta Base

### 🎯 Objetivo
Crear la clase `Conversor` que servirá como base para todos los conversores específicos.

### 📁 Archivo: `Conversor.java`

```java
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
    
    // ENCAPSULACIÓN: métodos getter
    public String getNombre() {
        return nombre;
    }
    
    public String getUnidadOrigen() {
        return unidadOrigen;
    }
    
    public String getUnidadDestino() {
        return unidadDestino;
    }
    
    // Método abstracto - ABSTRACCIÓN
    public abstract double convertir(double valor);
    
    // Método concreto compartido
    public String obtenerDescripcion() {
        return "Conversor de " + unidadOrigen + " a " + unidadDestino;
    }
    
    // Método protegido para validación
    protected boolean esValorValido(double valor) {
        return !Double.isNaN(valor) && Double.isFinite(valor);
    }
}
```

### 🔍 Explicación del Código

**Líneas 1-3**: Declaración del paquete y comentario de documentación
- Ubicamos la clase en el paquete correcto
- Documentamos el propósito de la clase

**Líneas 8-11**: Atributos privados (Encapsulación)
```java
private String nombre;        // Nombre del conversor (ej: "Temperatura")
private String unidadOrigen;  // Unidad de entrada (ej: "°C")
private String unidadDestino; // Unidad de salida (ej: "°F")
```

**Líneas 13-18**: Constructor
- Inicializa todos los atributos
- Garantiza que cada conversor tenga datos válidos

**Líneas 20-30**: Métodos getter (Encapsulación)
- Proporcionan acceso controlado a los atributos privados
- Mantienen la integridad de los datos

**Línea 33**: Método abstracto (Abstracción)
- Define QUÉ debe hacer cada conversor
- No define CÓMO se hace (eso lo hacen las clases hijas)

**Líneas 36-39**: Método concreto compartido
- Proporciona funcionalidad común a todos los conversores
- Puede ser sobrescrito por las clases hijas si necesitan comportamiento específico

**Líneas 42-45**: Método de validación protegido
- Accesible solo para las clases hijas
- Proporciona validación básica común

### ✅ Verificación
Después de crear esta clase:
- ✅ Compila sin errores
- ✅ Está en el paquete correcto
- ✅ Tiene todos los métodos necesarios

---

## 🌡️ Paso 2: Crear el Conversor de Temperatura

### 🎯 Objetivo
Implementar el primer conversor específico que convierte Celsius a Fahrenheit.

### 📁 Archivo: `ConversorTemperatura.java`

```java
package com.example.application.views.inicio;

/**
 * Conversor de temperatura (Celsius a Fahrenheit).
 * Implementa HERENCIA extendiendo la clase Conversor.
 */
public class ConversorTemperatura extends Conversor {
    
    public ConversorTemperatura() {
        // HERENCIA: llama al constructor de la clase padre
        super("Temperatura", "°C", "°F");
    }
    
    /**
     * POLIMORFISMO: Implementación específica del método abstracto.
     * Convierte de Celsius a Fahrenheit usando la fórmula: °F = °C × 9/5 + 32
     */
    @Override
    public double convertir(double celsius) {
        // Validación básica usando método heredado
        if (!esValorValido(celsius)) {
            throw new IllegalArgumentException("Valor de temperatura inválido");
        }
        
        // Validación específica para temperatura
        if (celsius < -273.15) {
            throw new IllegalArgumentException(
                "La temperatura no puede ser menor al cero absoluto (-273.15°C)");
        }
        
        // Fórmula de conversión
        return (celsius * 9.0 / 5.0) + 32.0;
    }
    
    /**
     * POLIMORFISMO: Sobrescribe el método padre para información específica.
     */
    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + " (Fórmula: °F = °C × 9/5 + 32)";
    }
}
```

### 🔍 Explicación Detallada

**Línea 7**: Herencia
```java
public class ConversorTemperatura extends Conversor
```
- `extends` establece la relación de herencia
- ConversorTemperatura "es-un" Conversor
- Hereda todos los atributos y métodos de la clase padre

**Líneas 9-12**: Constructor
```java
super("Temperatura", "°C", "°F");
```
- `super()` llama al constructor de la clase padre
- Inicializa los atributos heredados con valores específicos

**Líneas 18-32**: Implementación del método abstracto
```java
@Override
public double convertir(double celsius) {
```
- `@Override` indica que estamos sobrescribiendo un método
- Implementamos la lógica específica de conversión de temperatura

**Líneas 20-23**: Validación heredada
```java
if (!esValorValido(celsius)) {
```
- Usa el método `esValorValido()` heredado de la clase padre
- Demuestra reutilización de código

**Líneas 25-29**: Validación específica
```java
if (celsius < -273.15) {
```
- Validación específica del dominio de temperatura
- El cero absoluto es el límite físico más bajo

**Línea 32**: Fórmula de conversión
```java
return (celsius * 9.0 / 5.0) + 32.0;
```
- Implementa la fórmula matemática estándar
- Usa `9.0` y `5.0` para forzar aritmética de punto flotante

**Líneas 38-41**: Sobrescritura de método concreto
```java
return super.obtenerDescripcion() + " (Fórmula: °F = °C × 9/5 + 32)";
```
- Llama al método padre con `super.obtenerDescripcion()`
- Agrega información específica de temperatura

### 🧪 Prueba Manual
```java
// Crear instancia
ConversorTemperatura conversor = new ConversorTemperatura();

// Probar conversiones
System.out.println(conversor.convertir(0));     // Debería ser 32.0
System.out.println(conversor.convertir(100));   // Debería ser 212.0
System.out.println(conversor.convertir(-40));   // Debería ser -40.0
```

---

## 📏 Paso 3: Crear el Conversor de Longitud

### 🎯 Objetivo
Implementar el conversor que transforma metros a pies.

### 📁 Archivo: `ConversorLongitud.java`

```java
package com.example.application.views.inicio;

/**
 * Conversor de longitud (Metros a Pies).
 * Implementa HERENCIA extendiendo la clase Conversor.
 */
public class ConversorLongitud extends Conversor {
    
    // ENCAPSULACIÓN: constante privada
    private static final double METROS_A_PIES = 3.28084;
    
    public ConversorLongitud() {
        super("Longitud", "metros", "pies");
    }
    
    /**
     * POLIMORFISMO: Implementación específica para longitud.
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
    
    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + " (1 metro = 3.28084 pies)";
    }
}
```

### 🔍 Puntos Clave

**Constante estática**:
```java
private static final double METROS_A_PIES = 3.28084;
```
- `static`: Pertenece a la clase, no a instancias específicas
- `final`: No puede ser modificada
- `private`: Encapsulada dentro de la clase

**Validación específica**:
```java
if (metros < 0) {
    throw new IllegalArgumentException("La longitud no puede ser negativa");
}
```
- Las longitudes físicas no pueden ser negativas
- Cada conversor tiene sus propias reglas de validación

---

## ⚖️ Paso 4: Crear el Conversor de Peso

### 📁 Archivo: `ConversorPeso.java`

```java
package com.example.application.views.inicio;

/**
 * Conversor de peso (Kilogramos a Libras).
 */
public class ConversorPeso extends Conversor {
    
    private static final double KG_A_LIBRAS = 2.20462;
    
    public ConversorPeso() {
        super("Peso", "kg", "libras");
    }
    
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
    
    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + " (1 kg = 2.20462 libras)";
    }
}
```

---

## 💰 Paso 5: Crear el Conversor de Moneda

### 📁 Archivo: `ConversorMoneda.java`

```java
package com.example.application.views.inicio;

/**
 * Conversor de moneda (Dólares USD a Euros EUR).
 */
public class ConversorMoneda extends Conversor {
    
    private static final double USD_A_EUR = 0.85; // Tasa aproximada
    
    public ConversorMoneda() {
        super("Moneda", "USD", "EUR");
    }
    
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
    
    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + " (Tasa: 1 USD = 0.85 EUR aprox.)";
    }
}
```

### 💡 Nota sobre Tasas de Cambio
En una aplicación real, la tasa de cambio se obtendría de una API externa:
```java
// Ejemplo de mejora futura
private double obtenerTasaCambioActual() {
    // Llamada a API de tasas de cambio
    return apiService.getTasaCambio("USD", "EUR");
}
```

---

## 🧮 Paso 6: Crear la Calculadora de Conversores

### 🎯 Objetivo
Crear una clase que gestione todos los conversores y demuestre polimorfismo.

### 📁 Archivo: `CalculadoraConversores.java`

```java
package com.example.application.views.inicio;

import java.util.ArrayList;
import java.util.List;

/**
 * Calculadora que maneja múltiples conversores.
 * Demuestra POLIMORFISMO al trabajar con diferentes tipos de conversores.
 */
public class CalculadoraConversores {
    
    // ENCAPSULACIÓN: Lista privada de conversores
    private List<Conversor> conversores;
    
    public CalculadoraConversores() {
        this.conversores = new ArrayList<>();
        inicializarConversores();
    }
    
    /**
     * ENCAPSULACIÓN: Método privado para inicializar conversores.
     */
    private void inicializarConversores() {
        conversores.add(new ConversorTemperatura());
        conversores.add(new ConversorLongitud());
        conversores.add(new ConversorPeso());
        conversores.add(new ConversorMoneda());
    }
    
    /**
     * POLIMORFISMO: Trabaja con cualquier tipo de conversor.
     */
    public double realizarConversion(int indiceConversor, double valor) {
        if (indiceConversor < 0 || indiceConversor >= conversores.size()) {
            throw new IndexOutOfBoundsException("Índice de conversor inválido");
        }
        
        Conversor conversor = conversores.get(indiceConversor);
        return conversor.convertir(valor); // ¡Polimorfismo en acción!
    }
    
    /**
     * Retorna una copia de la lista para mantener encapsulación.
     */
    public List<Conversor> getConversores() {
        return new ArrayList<>(conversores);
    }
    
    public Conversor getConversor(int indice) {
        if (indice < 0 || indice >= conversores.size()) {
            throw new IndexOutOfBoundsException("Índice inválido");
        }
        return conversores.get(indice);
    }
    
    public int getCantidadConversores() {
        return conversores.size();
    }
}
```

### 🔍 Análisis del Polimorfismo

**Línea 38**: El poder del polimorfismo
```java
Conversor conversor = conversores.get(indiceConversor);
return conversor.convertir(valor);
```

¿Qué sucede aquí?
1. `conversor` es de tipo `Conversor` (la clase base)
2. Pero en realidad puede ser cualquier subclase (`ConversorTemperatura`, `ConversorLongitud`, etc.)
3. Cuando llamamos `convertir(valor)`, Java automáticamente llama al método correcto según el tipo real del objeto
4. ¡No necesitamos saber qué tipo específico es!

**Ejemplo de ejecución**:
```java
// Si conversores.get(0) devuelve un ConversorTemperatura
conversor.convertir(25); // Llama a ConversorTemperatura.convertir()

// Si conversores.get(1) devuelve un ConversorLongitud  
conversor.convertir(10); // Llama a ConversorLongitud.convertir()
```

### 🛡️ Encapsulación en la Lista

**Línea 44**: Retornar una copia
```java
return new ArrayList<>(conversores);
```

¿Por qué no retornar la lista directamente?
- ❌ `return conversores;` // Peligroso: permite modificación externa
- ✅ `return new ArrayList<>(conversores);` // Seguro: retorna una copia

Esto previene que código externo modifique nuestra lista interna:
```java
// Sin protección (MAL)
List<Conversor> lista = calculadora.getConversores();
lista.clear(); // ¡Esto borraría todos nuestros conversores!

// Con protección (BIEN)
List<Conversor> lista = calculadora.getConversores();
lista.clear(); // Solo borra la copia, no afecta la lista interna
```

---

## 🧪 Paso 7: Pruebas de los Conversores

### 🎯 Objetivo
Verificar que todos los conversores funcionan correctamente antes de crear la UI.

### 📁 Crear clase de prueba temporal

```java
// Archivo temporal: PruebaConversores.java
package com.example.application.views.inicio;

public class PruebaConversores {
    public static void main(String[] args) {
        CalculadoraConversores calc = new CalculadoraConversores();
        
        System.out.println("=== PRUEBAS DE CONVERSORES ===");
        
        // Prueba Temperatura
        System.out.println("\n🌡️ TEMPERATURA:");
        pruebaConversor(calc, 0, 0, "0°C → °F");      // Esperado: 32
        pruebaConversor(calc, 0, 100, "100°C → °F");  // Esperado: 212
        pruebaConversor(calc, 0, -40, "-40°C → °F");  // Esperado: -40
        
        // Prueba Longitud
        System.out.println("\n📏 LONGITUD:");
        pruebaConversor(calc, 1, 1, "1m → pies");      // Esperado: ~3.28
        pruebaConversor(calc, 1, 10, "10m → pies");    // Esperado: ~32.8
        
        // Prueba Peso
        System.out.println("\n⚖️ PESO:");
        pruebaConversor(calc, 2, 1, "1kg → libras");   // Esperado: ~2.20
        pruebaConversor(calc, 2, 70, "70kg → libras"); // Esperado: ~154.3
        
        // Prueba Moneda
        System.out.println("\n💰 MONEDA:");
        pruebaConversor(calc, 3, 100, "100 USD → EUR"); // Esperado: ~85
        pruebaConversor(calc, 3, 50, "50 USD → EUR");   // Esperado: ~42.5
        
        // Prueba de errores
        System.out.println("\n❌ PRUEBAS DE ERROR:");
        pruebaError(calc, 0, -300, "Temperatura bajo cero absoluto");
        pruebaError(calc, 1, -5, "Longitud negativa");
    }
    
    private static void pruebaConversor(CalculadoraConversores calc, 
                                       int indice, double valor, String descripcion) {
        try {
            double resultado = calc.realizarConversion(indice, valor);
            Conversor conv = calc.getConversor(indice);
            System.out.printf("%s: %.2f %s = %.2f %s\n", 
                descripcion, valor, conv.getUnidadOrigen(), 
                resultado, conv.getUnidadDestino());
        } catch (Exception e) {
            System.out.println(descripcion + ": ERROR - " + e.getMessage());
        }
    }
    
    private static void pruebaError(CalculadoraConversores calc, 
                                   int indice, double valor, String descripcion) {
        try {
            calc.realizarConversion(indice, valor);
            System.out.println(descripcion + ": ❌ Debería haber fallado");
        } catch (Exception e) {
            System.out.println(descripcion + ": ✅ Error esperado - " + e.getMessage());
        }
    }
}
```

### 🏃‍♂️ Ejecutar las Pruebas

1. **Compilar**: Asegúrate de que no hay errores de compilación
2. **Ejecutar**: Corre la clase `PruebaConversores`
3. **Verificar**: Los resultados deben ser similares a:

```
=== PRUEBAS DE CONVERSORES ===

🌡️ TEMPERATURA:
0°C → °F: 0.00 °C = 32.00 °F
100°C → °F: 100.00 °C = 212.00 °F
-40°C → °F: -40.00 °C = -40.00 °F

📏 LONGITUD:
1m → pies: 1.00 metros = 3.28 pies
10m → pies: 10.00 metros = 32.81 pies

⚖️ PESO:
1kg → libras: 1.00 kg = 2.20 libras
70kg → libras: 70.00 kg = 154.32 libras

💰 MONEDA:
100 USD → EUR: 100.00 USD = 85.00 EUR
50 USD → EUR: 50.00 USD = 42.50 EUR

❌ PRUEBAS DE ERROR:
Temperatura bajo cero absoluto: ✅ Error esperado - La temperatura no puede ser menor al cero absoluto (-273.15°C)
Longitud negativa: ✅ Error esperado - La longitud no puede ser negativa
```

### ✅ Verificación Final

Antes de continuar, asegúrate de que:
- ✅ Todas las conversiones dan resultados correctos
- ✅ Las validaciones funcionan (errores esperados)
- ✅ No hay errores de compilación
- ✅ Los mensajes de error son claros

---

## 🎉 Resumen del Progreso

### ✅ Lo que hemos logrado:

1. **Clase abstracta base** - Define la estructura común
2. **4 conversores específicos** - Implementan conversiones reales
3. **Calculadora gestora** - Demuestra polimorfismo
4. **Pruebas completas** - Verifican funcionamiento

### 🧠 Conceptos POO aplicados:

- ✨ **Abstracción**: Clase `Conversor` define el "qué" sin el "cómo"
- 🔒 **Encapsulación**: Atributos privados, métodos públicos controlados
- 🧬 **Herencia**: Conversores específicos extienden la clase base
- 🎭 **Polimorfismo**: `CalculadoraConversores` trabaja con cualquier conversor

### 🚀 Próximo paso:

Continúa con [Interfaz de Usuario con Vaadin](./interfaz-vaadin.md) para crear la interfaz web.

---

## 💡 Consejos para Extensión

### Agregar un Nuevo Conversor

¿Quieres agregar conversión de **Área** (metros² a pies²)?

```java
public class ConversorArea extends Conversor {
    private static final double M2_A_FT2 = 10.7639;
    
    public ConversorArea() {
        super("Área", "m²", "ft²");
    }
    
    @Override
    public double convertir(double metrosCuadrados) {
        if (!esValorValido(metrosCuadrados)) {
            throw new IllegalArgumentException("Valor de área inválido");
        }
        
        if (metrosCuadrados < 0) {
            throw new IllegalArgumentException("El área no puede ser negativa");
        }
        
        return metrosCuadrados * M2_A_FT2;
    }
}
```

Luego solo agregar en `CalculadoraConversores`:
```java
private void inicializarConversores() {
    // ... conversores existentes ...
    conversores.add(new ConversorArea()); // ¡Solo esta línea!
}
```

¡El resto del sistema funciona automáticamente!

---

*¡Felicitaciones! Has implementado exitosamente el backend completo de la aplicación usando los principios de POO. El código está listo para la interfaz de usuario.*