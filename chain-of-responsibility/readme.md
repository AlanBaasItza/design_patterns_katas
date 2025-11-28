# Chain of Responsibility

## Contexto del problema

Imagina que estás desarrollando un sistema para **procesar solicitudes de soporte** (tickets) en una empresa.  
Dependiendo de la complejidad del problema, la solicitud debería ser atendida por diferentes niveles:

- Soporte de **nivel 1** (L1): problemas simples.
- Soporte de **nivel 2** (L2): problemas más complejos.
- Soporte de **nivel 3** (L3): problemas críticos o avanzados.

Una implementación ingenua suele verse así:

- Una sola clase con un método `handleRequest` lleno de `if/else` que decide quién maneja el ticket.
- Lógica que conoce **todos** los niveles de soporte (L1, L2, L3).
- Dificultad para agregar nuevos niveles sin modificar ese método.

Este escenario es ideal para aplicar el patrón **Chain of Responsibility**.

---

## Explicación del patrón

El patrón **Chain of Responsibility** permite pasar una solicitud a través de una **cadena de manejadores**.  
Cada manejador decide:

- Si procesa la solicitud, o
- Si la pasa al siguiente manejador en la cadena.

Estructura típica:

- **Handler (abstracto o interfaz)**: define un método para manejar la solicitud y una referencia al siguiente manejador.
- **Concrete Handlers**: implementan el manejo concreto (por ejemplo, `Level1SupportHandler`, `Level2SupportHandler`, etc.).
- **Client**: inicia el procesamiento enviando la solicitud al primer manejador de la cadena.

---

## Cuándo usar este patrón

Usa **Chain of Responsibility** cuando:

- Quieres **desacoplar** el emisor de una solicitud de su receptor.
- Quieres que **varios objetos tengan la oportunidad de manejar la solicitud**.
- Quieres evitar condicionales grandes para decidir quién maneja qué.

Evítalo cuando:

- Necesitas saber exactamente cuál manejador procesó la solicitud.
- La cadena es muy larga y puede afectar el rendimiento (múltiples pasos innecesarios).

---

## Beneficios y principios SOLID aplicados

**Beneficios:**

- Reduce condicionales `if/else` para la selección de quién maneja algo.
- Desacopla al emisor de la solicitud de sus posibles receptores.
- Permite reconfigurar la cadena de manejadores sin cambiar el código de los clientes.

**Principios SOLID relacionados:**

- **Single Responsibility Principle (SRP)**  
  Cada manejador se enfoca en una sola responsabilidad: decidir si maneja o delega.

- **Open/Closed Principle (OCP)**  
  Puedes agregar nuevos manejadores sin modificar los existentes.

- **Dependency Inversion Principle (DIP)**  
  El cliente depende de la abstracción del manejador, no de implementaciones concretas.

---

## Referencias externas

- [Refactoring Guru – Chain of Responsibility](https://refactoring.guru/design-patterns/chain-of-responsibility)
- [Wikipedia – Chain-of-responsibility pattern](https://en.wikipedia.org/wiki/Chain-of-responsibility_pattern)
- [Head First Design Patterns – Chain of Responsibility](https://www.oreilly.com/library/view/head-first-design/0596007124/)

---

## Estructura en este repositorio

```text
chain-of-responsibility/
├── README.md
├── challenge/
│   ├── README.md
│   ├── Main.java
│   └── SupportRequestHandler.java   # Implementación con if/else por nivel
└── solution/
    ├── README.md
    ├── Main.java
    ├── SupportRequest.java          # Solicitud
    ├── SupportHandler.java          # Handler base
    ├── Level1SupportHandler.java    # Concrete Handler
    ├── Level2SupportHandler.java    # Concrete Handler
    └── Level3SupportHandler.java    # Concrete Handler
```

Empieza leyendo el [`challenge/README.md`](./challenge/README.md), intenta refactorizar el código por tu cuenta y solo después revisa la carpeta [`solution/`](./solution).