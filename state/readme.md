# State

## Contexto del problema

Imagina que estás desarrollando un sistema para controlar un **reproductor de música**.  
El reproductor puede estar en distintos **estados**:

- `STOPPED` (detenido)
- `PLAYING` (reproduciendo)
- `PAUSED` (pausado)

Dependiendo del estado actual:

- Si el usuario presiona **play**:
  - Desde `STOPPED` → comienza a reproducir.
  - Desde `PLAYING` → quizá se ignora o reinicia.
  - Desde `PAUSED` → reanuda la reproducción.
- Si presiona **pause**:
  - Desde `PLAYING` → pasa a `PAUSED`.
  - Desde `STOPPED` → no hace nada.
- Si presiona **stop**:
  - Desde `PLAYING` o `PAUSED` → vuelve a `STOPPED`.

Una implementación ingenua suele mezclar toda esta lógica en una sola clase:

- Muchos `if/else` o `switch` sobre una variable `state`.
- Lógica para cada transición en múltiples métodos.
- Dificultad para agregar nuevos estados o cambiar el comportamiento sin romper todo.

Este es un escenario típico para aplicar el patrón **State**.

---

## Explicación del patrón

El patrón **State** permite que un objeto altere su comportamiento cuando cambia su **estado interno**.  
El objeto aparenta cambiar su clase.

Estructura típica:

- **Context**: objeto cuyo comportamiento cambia según su estado (por ejemplo, `MusicPlayer`).
- **State (Interface)**: interfaz común para los distintos estados (por ejemplo, `PlayerState`).
- **Concrete States**: implementaciones concretas para cada estado (`StoppedState`, `PlayingState`, `PausedState`).

Cada estado conoce:

- Cómo responder a las acciones (play, pause, stop).
- A qué otro estado se debe transicionar.

---

## Cuándo usar este patrón

Usa **State** cuando:

- El comportamiento de un objeto depende de su estado interno.
- Tienes muchos condicionamientos `if/else` o `switch` basados en ese estado.
- Quieres **organizar** el comportamiento de cada estado en clases separadas.

Evítalo cuando:

- El número de estados es muy pequeño y no se espera que crezca.
- El comportamiento por estado es trivial y no justifica el costo de varias clases.

---

## Beneficios y principios SOLID aplicados

**Beneficios:**

- Elimina condicionales complejos basados en el estado.
- Separa el comportamiento específico de cada estado en su propia clase.
- Facilita agregar nuevos estados o modificar los existentes.

**Principios SOLID relacionados:**

- **Single Responsibility Principle (SRP)**  
  Cada clase de estado tiene una responsabilidad clara: definir el comportamiento del reproductor en un estado particular.

- **Open/Closed Principle (OCP)**  
  Puedes añadir nuevos estados sin modificar el código del contexto.

- **Liskov Substitution Principle (LSP)**  
  Cualquier implementación de `PlayerState` debe poder usarse donde se espere un estado.

---

## Referencias externas

- [Refactoring Guru – State](https://refactoring.guru/design-patterns/state)
- [Wikipedia – State pattern](https://en.wikipedia.org/wiki/State_pattern)
- [Head First Design Patterns – State](https://www.oreilly.com/library/view/head-first-design/0596007124/)

---

## Estructura en este repositorio

```text
state/
├── README.md
├── challenge/
│   ├── README.md
│   ├── Main.java
│   └── MusicPlayer.java        # Implementación con enum/strings y muchos if/else
└── solution/
    ├── README.md
    ├── Main.java
    ├── PlayerState.java        # State
    ├── StoppedState.java       # Concrete State
    ├── PlayingState.java       # Concrete State
    ├── PausedState.java        # Concrete State
    └── MusicPlayer.java        # Context
```

Empieza leyendo el [`challenge/README.md`](./challenge/README.md), intenta refactorizar el código por tu cuenta y solo después revisa la carpeta [`solution/`](./solution).