# Command

## Contexto del problema

Imagina que estás desarrollando una aplicación de escritorio que tiene un **editor de texto simple** con botones:

- **Escribir texto**
- **Deshacer**
- En el futuro: **Rehacer**, **copiar/pegar**, **borrar línea**, etc.

Una implementación ingenua suele hacer que los botones llamen directamente métodos concretos del editor:

- `editor.writeText("...")`
- `editor.clear()`
- `editor.undoLastOperation()`

Problemas típicos:

- El código de la interfaz (UI) queda **fuertemente acoplado** al editor.
- Implementar funcionalidades como **deshacer/rehacer**, **historias de comandos**, **macros**, etc., se vuelve complicado.
- No hay una manera uniforme de representar **“una acción”**.

Este es un escenario ideal para aplicar el patrón **Command**.

---

## Explicación del patrón

El patrón **Command** encapsula una **petición (acción)** como un objeto, permitiendo:

- Parametrizar métodos con diferentes peticiones.
- Colocar peticiones en una cola.
- Registrar operaciones para **deshacer**.

Estructura típica:

- **Command (Interface)**: declara un método `execute()` (y opcionalmente `undo()`).
- **Concrete Commands**: implementan `execute()` llamando a un *receiver* (receptor), por ejemplo, `WriteTextCommand`.
- **Receiver**: objeto que realiza el trabajo real (por ejemplo, `TextEditor`).
- **Invoker**: invoca el comando (por ejemplo, un botón o un menú).
- **Client**: configura el invoker con comandos concretos.

---

## Cuándo usar este patrón

Usa **Command** cuando:

- Quieres **desacoplar** a quien solicita una acción (invoker) de quien la ejecuta (receiver).
- Quieres poder **deshacer/rehacer** operaciones.
- Quieres **registrar** o **programar** acciones (colas, macros, logs).
- Tienes muchos botones/acciones de UI que deben ejecutar operaciones sobre un mismo receptor.

Evítalo cuando:

- Solo tienes una o dos acciones muy simples y no necesitas deshacer, colas, etc.
- La complejidad de tener clases de comandos no está justificada.

---

## Beneficios y principios SOLID aplicados

**Beneficios:**

- Desacopla el invocador del receptor.
- Estándariza la forma de representar una acción como objeto.
- Facilita deshacer/rehacer manteniendo un historial de comandos.
- Facilita añadir nuevas acciones sin cambiar el código del invocador.

**Principios SOLID relacionados:**

- **Single Responsibility Principle (SRP)**  
  Cada comando tiene una responsabilidad clara: ejecutar una acción específica sobre el receptor.

- **Open/Closed Principle (OCP)**  
  Puedes agregar nuevos comandos sin modificar el código existente del invocador.

- **Dependency Inversion Principle (DIP)**  
  El invocador depende de la abstracción `Command`, no de implementaciones concretas.

---

## Referencias externas

- [Refactoring Guru – Command](https://refactoring.guru/design-patterns/command)
- [Wikipedia – Command pattern](https://en.wikipedia.org/wiki/Command_pattern)
- [Head First Design Patterns – Command](https://www.oreilly.com/library/view/head-first-design/0596007124/)

---

## Estructura en este repositorio

```text
command/
├── README.md
├── challenge/
│   ├── README.md
│   ├── Main.java
│   └── TextEditor.java          # Lógica directa sin comandos
└── solution/
    ├── README.md
    ├── Main.java
    ├── Command.java             # Interface Command
    ├── TextEditor.java          # Receiver
    ├── WriteTextCommand.java    # Concrete Command
    ├── ClearTextCommand.java    # Concrete Command
    └── CommandInvoker.java      # Invoker con historial (deshacer simple)
```

Empieza leyendo el [`challenge/README.md`](./challenge/README.md), intenta refactorizar el código por tu cuenta y solo después revisa la carpeta [`solution/`](./solution).