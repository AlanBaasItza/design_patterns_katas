# Patrones de Diseño en Java – Code Katas

Repositorio de práctica para **patrones de diseño de software** implementados en **Java**, basado en la estructura del proyecto de referencia [design_patterns_katas](https://github.com/luisburgos/design_patterns_katas).

El objetivo es **comprender y aplicar patrones de diseño** mediante pequeños retos (**Code Katas**) que simulan código “problemático” y su posterior refactorización utilizando un patrón específico.

---

## Objetivo del repositorio

- Practicar la **identificación de malos olores de diseño** en código existente.
- Aplicar **patrones de diseño** para mejorar:
  - Legibilidad
  - Mantenibilidad
  - Extensibilidad
  - Alineación con principios **SOLID**
- Desarrollar el hábito de **refactorizar con intención**, no solo “hacer que funcione”.

Cada patrón incluye:

- Un **challenge**: código inicial a refactorizar.
- Una **solution**: posible implementación usando el patrón.
- Documentación con:
  - Contexto del problema
  - Explicación del patrón
  - Cuándo usarlo
  - Beneficios y principios SOLID
  - Referencias externas

---

## Patrones implementados

### Patrones Creacionales

- [Builder](./builder)

### Patrones Estructurales

- [Decorator](./decorator)
- [Composite](./composite)
- [Facade](./facade)
- [Proxy](./proxy)

### Patrones de Comportamiento

- [Strategy](./strategy)
- [State](./state)
- [Chain of Responsibility](./chain-of-responsibility)
- [Template Method](./template-method)
- [Command](./command)

---

## Cómo usar este repositorio

1. Elige un patrón (por ejemplo, `builder/`).
2. Lee el **README principal del patrón** para entender:
   - El contexto del problema
   - El patrón a aplicar
3. Entra en la carpeta `challenge/`:
   - Lee el `README.md` del reto
   - Estudia el código de `Main.java` y las demás clases
   - Refactoriza el código por tu cuenta
4. Solo después de intentar el reto:
   - Revisa la carpeta `solution/`
   - Lee su `README.md`
   - Compara la implementación con tu solución

---

## Requisitos

- Java 8+ (o superior)
- Un IDE o editor de tu preferencia (IntelliJ IDEA, Eclipse, VS Code, etc.)

Para compilar y ejecutar desde consola (ejemplo):

```bash
cd builder/challenge
javac Main.java
java Main
```

*(Ajusta los comandos según los paquetes que utilices.)*

---

## Recursos adicionales

- [Refactoring Guru – Design Patterns](https://refactoring.guru/design-patterns)
- [Head First Design Patterns](https://www.oreilly.com/library/view/head-first-design/0596007124/)
- [Design Patterns: Elements of Reusable Object-Oriented Software](https://en.wikipedia.org/wiki/Design_Patterns)
- [SOLID Principles](https://en.wikipedia.org/wiki/SOLID)

---

## Créditos

Este repositorio está inspirado en el proyecto original de [Luis Burgos – design_patterns_katas](https://github.com/luisburgos/design_patterns_katas), adaptado e implementado en **Java**.