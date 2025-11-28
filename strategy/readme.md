# Strategy

## Contexto del problema

Imagina que estás desarrollando un sistema para **calcular el precio final de un pedido** en una tienda online.  
Dependiendo del tipo de cliente o de una promoción, el sistema puede aplicar distintos **descuentos**:

- Descuento por cliente regular.
- Descuento por cliente VIP.
- Descuento por temporada (Black Friday, Navidad, etc.).
- Sin descuento.

Una implementación ingenua suele terminar con:

- Un método `calculateTotal` con muchos `if/else` o `switch` para cada tipo de descuento.
- Dificultad para agregar nuevos tipos de descuento sin modificar ese método.
- Código difícil de probar y mantener.

Este es un escenario típico donde el patrón **Strategy** resulta útil.

---

## Explicación del patrón

El patrón **Strategy** define una **familia de algoritmos** (estrategias), los encapsula y los hace **intercambiables**.  
Permite que el algoritmo varíe independientemente del cliente que lo usa.

Estructura típica:

- **Strategy (Interface)**: interfaz común para todos los algoritmos (por ejemplo, `DiscountStrategy`).
- **Concrete Strategies**: implementaciones concretas del algoritmo (por ejemplo, `NoDiscountStrategy`, `RegularDiscountStrategy`, `VipDiscountStrategy`).
- **Context**: clase que utiliza una `Strategy` para realizar su lógica (por ejemplo, `PriceCalculator`).

---

## Cuándo usar este patrón

Usa **Strategy** cuando:

- Tienes varias maneras de realizar una tarea (varios algoritmos) y quieres poder cambiar entre ellas.
- No quieres usar múltiples `if/else` o `switch` basados en un tipo.
- Quieres poder agregar nuevos comportamientos sin modificar el código cliente.

Evítalo cuando:

- Solo hay una implementación que nunca cambiará.
- La lógica de selección de estrategia es trivial y no crecerá.

---

## Beneficios y principios SOLID aplicados

**Beneficios:**

- Elimina condicionales complejos para seleccionar comportamientos.
- Hace que los algoritmos sean **intercambiables** en tiempo de ejecución.
- Facilita agregar nuevas estrategias sin tocar el código existente.

**Principios SOLID relacionados:**

- **Single Responsibility Principle (SRP)**  
  Cada estrategia se enfoca en un solo algoritmo de descuento.

- **Open/Closed Principle (OCP)**  
  Puedes agregar nuevas estrategias sin modificar el código del contexto o del cliente.

- **Dependency Inversion Principle (DIP)**  
  El contexto depende de la **abstracción** (`DiscountStrategy`), no de implementaciones concretas.

---

## Referencias externas

- [Refactoring Guru – Strategy](https://refactoring.guru/design-patterns/strategy)
- [Wikipedia – Strategy pattern](https://en.wikipedia.org/wiki/Strategy_pattern)
- [Head First Design Patterns – Strategy](https://www.oreilly.com/library/view/head-first-design/0596007124/)

---

## Estructura en este repositorio

```text
strategy/
├── README.md
├── challenge/
│   ├── README.md
│   ├── Main.java
│   └── PriceCalculator.java   # Implementación con if/else por tipo de cliente
└── solution/
    ├── README.md
    ├── Main.java
    ├── DiscountStrategy.java        # Strategy
    ├── NoDiscountStrategy.java      # Concrete Strategy
    ├── RegularDiscountStrategy.java # Concrete Strategy
    ├── VipDiscountStrategy.java     # Concrete Strategy
    └── PriceCalculator.java         # Context
```

Empieza leyendo el [`challenge/README.md`](./challenge/README.md), intenta refactorizar el código por tu cuenta y solo después revisa la carpeta [`solution/`](./solution).