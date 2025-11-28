# Decorator

## Contexto del problema

Imagina que estás desarrollando un sistema para calcular el **costo de un pedido de café** en una cafetería. El cliente puede elegir un café base y luego agregar distintos **extras**:

- Leche
- Azúcar
- Canela
- Chocolate
- etc.

Una solución ingenua suele terminar así:

- Muchas **subclases** para cada combinación (`CoffeeWithMilkAndSugar`, `CoffeeWithSugarAndCinnamon`, ...).
- Muchos `if` / `switch` comprobando qué extras están activos.
- Duplicación de lógica para calcular el precio y la descripción.

Este es un escenario típico donde el patrón **Decorator** ayuda a manejar combinaciones de funcionalidades de forma **flexible y extensible**.

---

## Explicación del patrón

El patrón **Decorator** permite añadir comportamientos de forma **dinámica** a un objeto, envolviéndolo en otros objetos llamados **decoradores**, sin modificar su clase original.

Estructura típica:

- **Component**: interfaz común para los objetos (por ejemplo, `Coffee`).
- **Concrete Component**: implementación básica (por ejemplo, `SimpleCoffee`).
- **Decorator**: clase abstracta que implementa la interfaz `Component` y contiene una referencia a otro `Component`.
- **Concrete Decorators**: añaden responsabilidades extra al componente (por ejemplo, `MilkDecorator`, `SugarDecorator`).

---

## Cuándo usar este patrón

Usa **Decorator** cuando:

- Quieres añadir funcionalidades de forma **combinable** (múltiples extras).
- No quieres crear una explosión de subclases para cada combinación posible.
- Quieres respetar el principio de **abierto/cerrado (OCP)**: agregar nuevas funcionalidades sin modificar clases existentes.

Evítalo cuando:

- El número de decoradores anidados se vuelve excesivo y difícil de seguir.
- La lógica adicional podría modelarse mejor como una simple composición o configuración sin necesidad de anidamiento.

---

## Beneficios y principios SOLID aplicados

**Beneficios:**

- Permite **combinar comportamientos** en tiempo de ejecución (por ejemplo, café con leche y azúcar y canela).
- Evita la explosión de subclases.
- Mantiene las clases simples y enfocadas.

**Principios SOLID relacionados:**

- **Single Responsibility Principle (SRP)**  
  Cada decorador añade una sola responsabilidad bien definida (ej. solo leche, solo azúcar).

- **Open/Closed Principle (OCP)**  
  Puedes crear nuevos decoradores para añadir funcionalidades sin modificar las clases base.

- **Liskov Substitution Principle (LSP)**  
  Un decorador debe poder usarse en lugar del componente base sin romper el código cliente.

---

## Referencias externas

- [Refactoring Guru – Decorator](https://refactoring.guru/design-patterns/decorator)
- [Wikipedia – Decorator pattern](https://en.wikipedia.org/wiki/Decorator_pattern)
- [Head First Design Patterns – Decorator](https://www.oreilly.com/library/view/head-first-design/0596007124/)

---

## Estructura en este repositorio

```text
decorator/
├── README.md
├── challenge/
│   ├── README.md
│   ├── Main.java
│   └── CoffeeOrder.java       # Implementación con ifs y banderas
└── solution/
    ├── README.md
    ├── Main.java
    ├── Coffee.java            # Componente
    ├── SimpleCoffee.java      # Componente concreto
    ├── CoffeeDecorator.java   # Decorador base
    ├── MilkDecorator.java     # Decorador concreto
    └── SugarDecorator.java    # Decorador concreto
```

Empieza leyendo el [`challenge/README.md`](./challenge/README.md), intenta refactorizar el código por tu cuenta y solo después revisa la carpeta [`solution/`](./solution).