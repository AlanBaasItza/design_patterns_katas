# Template Method

## Contexto del problema

Imagina que estás desarrollando un sistema para ejecutar **tareas de procesamiento de datos**.  
Cada tarea sigue una **secuencia general de pasos**, por ejemplo:

1. Cargar datos.
2. Procesar datos.
3. Generar un reporte.
4. Guardar o mostrar resultados.

Pero cada tipo de tarea implementa esos pasos con **detalles distintos**:

- Una tarea procesa archivos CSV.
- Otra tarea procesa información desde una API.
- Otra tarea procesa datos de una base de datos.

Una implementación ingenua suele terminar con:

- Clases que duplican la secuencia de pasos.
- Mucho código copiado/pegado para “cargar, procesar, generar reporte”.
- Dificultad para garantizar que todas las tareas sigan el **mismo flujo**.

Este es un buen escenario para el patrón **Template Method**.

---

## Explicación del patrón

El patrón **Template Method** define el **esqueleto de un algoritmo** (una secuencia de pasos) en una operación, delegando algunos pasos a **subclases**.  
Las subclases pueden redefinir ciertos pasos del algoritmo sin cambiar su estructura general.

Estructura típica:

- **Abstract Class (Template)**: define el método plantilla (`templateMethod`) que:
  - Fija el orden de los pasos.
  - Implementa pasos comunes.
  - Declara métodos abstractos para pasos variables.
- **Concrete Classes**: implementan los pasos variables definidos como abstractos.

---

## Cuándo usar este patrón

Usa **Template Method** cuando:

- Varias clases comparten un mismo flujo general de operaciones, pero algunos pasos cambian.
- Quieres evitar que las subclases cambien el **orden** del algoritmo.
- Quieres reutilizar código común y dejar en manos de las subclases los detalles específicos.

Evítalo cuando:

- Casi todos los pasos cambian y el “esqueleto” común es muy pequeño o inexistente.
- Prefieres composición sobre herencia para este tipo de variación (por ejemplo, con Strategy).

---

## Beneficios y principios SOLID aplicados

**Beneficios:**

- Evita duplicación de la secuencia de pasos.
- Hace explícito el **flujo común** de un proceso.
- Permite extender el comportamiento implementando solo los pasos que cambian.

**Principios SOLID relacionados:**

- **Single Responsibility Principle (SRP)**  
  La clase base se ocupa del flujo general; las subclases se ocupan de los detalles específicos.

- **Open/Closed Principle (OCP)**  
  Puedes agregar nuevas variantes del algoritmo creando nuevas subclases sin modificar el “template”.

---

## Referencias externas

- [Refactoring Guru – Template Method](https://refactoring.guru/design-patterns/template-method)
- [Wikipedia – Template method pattern](https://en.wikipedia.org/wiki/Template_method_pattern)
- [Head First Design Patterns – Template Method](https://www.oreilly.com/library/view/head-first-design/0596007124/)

---

## Estructura en este repositorio

```text
template-method/
├── README.md
├── challenge/
│   ├── README.md
│   ├── Main.java
│   └── CsvReportGenerator.java     # Implementación concreta sin template
└── solution/
    ├── README.md
    ├── Main.java
    ├── DataProcessor.java          # Clase base (Template)
    ├── CsvDataProcessor.java       # Subclase concreta
    └── ApiDataProcessor.java       # Otra subclase concreta
```

Empieza leyendo el [`challenge/README.md`](./challenge/README.md), intenta refactorizar el código por tu cuenta y solo después revisa la carpeta [`solution/`](./solution).