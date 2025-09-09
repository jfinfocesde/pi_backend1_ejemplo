# 🧠 Conceptos de POO en el Conversor Universal

## Introducción

La **Programación Orientada a Objetos (POO)** es un paradigma de programación que organiza el código en **objetos** que contienen datos (atributos) y código (métodos). En nuestro proyecto del Conversor Universal, implementamos los **cuatro pilares fundamentales** de POO de manera práctica y clara.

## 🏛️ Los Cuatro Pilares de POO

### 1. ✨ Abstracción

**¿Qué es?**
La abstracción nos permite definir las características esenciales de un objeto sin preocuparnos por los detalles de implementación.

**¿Cómo se implementa en nuestro proyecto?**

#### Clase Abstracta `Conversor`
```java
public abstract class Conversor {
    // Atributos comunes a todos los conversores
    private String nombre;
    private String unidadOrigen;
    private String unidadDestino;
    
    // Método abstracto - ABSTRACCIÓN
    public abstract double convertir(double valor);
    
    // Método concreto compartido
    public String obtenerDescripcion() {
        return "Conversor de " + unidadOrigen + " a " + unidadDestino;
    }
}
```

**Explicación:**
- La clase `Conversor` define **QUÉ** debe hacer un conversor (convertir valores)
- **NO** define **CÓMO** se hace la conversión (eso lo hacen las clases hijas)
- El método `convertir()` es abstracto: obliga a las clases hijas a implementarlo

**Ventajas:**
- ✅ Define un "contrato" que deben cumplir todos los conversores
- ✅ Permite trabajar con diferentes tipos de conversores de manera uniforme
- ✅ Facilita el mantenimiento y la extensión del código

---

### 2. 🔒 Encapsulación

**¿Qué es?**
La encapsulación oculta los detalles internos de un objeto y controla el acceso a sus datos mediante métodos públicos.

**¿Cómo se implementa en nuestro proyecto?**

#### Atributos Privados
```java
public class ConversorTemperatura extends Conversor {
    // ENCAPSULACIÓN: atributos privados
    private String nombre;
    private String unidadOrigen;
    private String unidadDestino;
    
    // ENCAPSULACIÓN: métodos públicos para acceder a los datos
    public String getNombre() {
        return nombre;
    }
    
    public String getUnidadOrigen() {
        return unidadOrigen;
    }
}
```

#### Validación Interna
```java
protected boolean esValorValido(double valor) {
    return !Double.isNaN(valor) && Double.isFinite(valor);
}

@Override
public double convertir(double celsius) {
    // ENCAPSULACIÓN: validación interna
    if (!esValorValido(celsius)) {
        throw new IllegalArgumentException("Valor inválido");
    }
    
    if (celsius < -273.15) {
        throw new IllegalArgumentException("Temperatura menor al cero absoluto");
    }
    
    return (celsius * 9.0 / 5.0) + 32.0;
}
```

**Explicación:**
- Los atributos son **privados**: no se pueden modificar directamente desde fuera
- Los métodos **getter** controlan cómo se accede a los datos
- La validación está **encapsulada** dentro del método `convertir()`

**Ventajas:**
- ✅ Protege la integridad de los datos
- ✅ Permite cambiar la implementación interna sin afectar el código externo
- ✅ Facilita la depuración y el mantenimiento

---

### 3. 🧬 Herencia

**¿Qué es?**
La herencia permite crear nuevas clases basadas en clases existentes, heredando sus atributos y métodos.

**¿Cómo se implementa en nuestro proyecto?**

#### Jerarquía de Clases
```
        Conversor (clase abstracta)
           ↙    ↘    ↘    ↘
ConversorTemp  ConversorLong  ConversorPeso  ConversorMoneda
```

#### Ejemplo de Herencia
```java
// HERENCIA: ConversorTemperatura extiende Conversor
public class ConversorTemperatura extends Conversor {
    
    public ConversorTemperatura() {
        // Llama al constructor de la clase padre
        super("Temperatura", "°C", "°F");
    }
    
    // HERENCIA: hereda todos los métodos de Conversor
    // POLIMORFISMO: implementa el método abstracto
    @Override
    public double convertir(double celsius) {
        // Usa método heredado para validación
        if (!esValorValido(celsius)) {
            throw new IllegalArgumentException("Valor inválido");
        }
        
        return (celsius * 9.0 / 5.0) + 32.0;
    }
}
```

**Explicación:**
- `ConversorTemperatura` **hereda** de `Conversor`
- Obtiene automáticamente todos los atributos y métodos de la clase padre
- Puede usar `super()` para llamar al constructor padre
- Puede usar métodos heredados como `esValorValido()`

**Ventajas:**
- ✅ Reutiliza código existente
- ✅ Establece relaciones "es-un" (ConversorTemperatura ES-UN Conversor)
- ✅ Facilita el mantenimiento y la consistencia

---

### 4. 🎭 Polimorfismo

**¿Qué es?**
El polimorfismo permite que objetos de diferentes clases respondan al mismo mensaje de manera específica.

**¿Cómo se implementa en nuestro proyecto?**

#### Polimorfismo en Acción
```java
public class CalculadoraConversores {
    private List<Conversor> conversores;
    
    public double realizarConversion(int indice, double valor) {
        // POLIMORFISMO: no sabemos qué tipo específico de conversor es
        Conversor conversor = conversores.get(indice);
        
        // POLIMORFISMO: cada conversor implementa convertir() de manera diferente
        return conversor.convertir(valor);
    }
}
```

#### Diferentes Implementaciones del Mismo Método
```java
// En ConversorTemperatura
@Override
public double convertir(double celsius) {
    return (celsius * 9.0 / 5.0) + 32.0;
}

// En ConversorLongitud
@Override
public double convertir(double metros) {
    return metros * 3.28084;
}

// En ConversorPeso
@Override
public double convertir(double kilogramos) {
    return kilogramos * 2.20462;
}
```

#### Sobrescritura de Métodos
```java
// POLIMORFISMO: cada conversor puede personalizar la descripción
@Override
public String obtenerDescripcion() {
    return super.obtenerDescripcion() + " (Fórmula: °F = °C × 9/5 + 32)";
}
```

**Explicación:**
- El mismo método `convertir()` se comporta diferente según el tipo de conversor
- La `CalculadoraConversores` puede trabajar con cualquier tipo de conversor
- Cada clase puede **sobrescribir** métodos para comportamiento específico

**Ventajas:**
- ✅ Permite escribir código más flexible y extensible
- ✅ Facilita agregar nuevos tipos de conversores sin modificar código existente
- ✅ Mejora la legibilidad y mantenibilidad del código

---

## 🔄 Cómo Trabajan Juntos los Cuatro Pilares

### Ejemplo Práctico: Agregar un Nuevo Conversor

Supongamos que queremos agregar un conversor de **Volumen** (Litros a Galones):

```java
// 1. HERENCIA: extiende la clase base
public class ConversorVolumen extends Conversor {
    
    // 2. ENCAPSULACIÓN: constante privada
    private static final double LITROS_A_GALONES = 0.264172;
    
    public ConversorVolumen() {
        // 3. HERENCIA: usa constructor padre
        super("Volumen", "litros", "galones");
    }
    
    // 4. POLIMORFISMO: implementación específica
    @Override
    public double convertir(double litros) {
        // 5. ENCAPSULACIÓN: usa validación heredada
        if (!esValorValido(litros)) {
            throw new IllegalArgumentException("Valor inválido");
        }
        
        return litros * LITROS_A_GALONES;
    }
}
```

**¿Qué necesitamos cambiar en el resto del código?**
¡**NADA**! Gracias a los principios de POO:

- La `CalculadoraConversores` automáticamente puede trabajar con el nuevo conversor
- La interfaz de usuario no necesita cambios
- El polimorfismo se encarga del resto

---

## 🎯 Beneficios de Usar POO en Nuestro Proyecto

### ✅ Mantenibilidad
- Cada conversor está en su propia clase
- Los cambios en un conversor no afectan a otros
- El código está bien organizado y es fácil de entender

### ✅ Extensibilidad
- Agregar nuevos conversores es muy fácil
- No necesitamos modificar código existente
- El sistema crece de manera ordenada

### ✅ Reutilización
- La lógica común está en la clase base
- Los métodos de validación se reutilizan
- No hay duplicación de código

### ✅ Flexibilidad
- Podemos cambiar la implementación de cualquier conversor
- El polimorfismo permite tratar todos los conversores igual
- El sistema es adaptable a nuevos requisitos

---

## 🚀 Próximos Pasos

Ahora que entiendes los conceptos de POO implementados, continúa con:

- [Arquitectura del Código](./arquitectura.md): Análisis detallado de la estructura
- [Implementación Paso a Paso](./implementacion-paso-a-paso.md): Cómo crear cada componente

---

*¡La POO no es solo teoría, es una herramienta poderosa para crear software mejor estructurado y más mantenible!*