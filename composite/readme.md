# Composite

## Contexto del problema

Imagina que estás construyendo un sistema para gestionar el **contenido de un curso online**. Un curso está compuesto por:

- Módulos
- Lecciones
- Recursos individuales (videos, PDFs, quizzes, etc.)

Al representar esta estructura en código, es común terminar con muchas colecciones anidadas y lógica repetida:

- Métodos que recorren listas de módulos, que a su vez recorren listas de lecciones, etc.
- Código cliente que debe saber si está tratando con un “contenedor” (módulo) o un “elemento” (recurso).
- Duplicación de lógica para operaciones comunes:
  - Calcular la **duración total** del curso.
  - Listar el **contenido**.
  - Contar el número de **recursos**.

Este es un escenario ideal para el patrón **Composite**, que permite tratar objetos individuales y compuestos de forma **uniforme**.

---

## Explicación del patrón

El patrón **Composite** permite componer objetos en estructuras de árbol para representar jerarquías “parte-todo”. El patrón permite a los clientes tratar objetos individuales y compuestos de manera uniforme.

Estructura típica:

- **Component**: interfaz común para todos los objetos en la composición (por ejemplo, `CourseComponent`).
- **Leaf**: representa objetos “hoja” que no tienen hijos (por ejemplo, `Resource`).
- **Composite**: representa objetos que pueden contener otros componentes (por ejemplo, `Module`, `Lesson`).

Todos los componentes exponen la misma interfaz, de modo que el cliente no necesita diferenciar entre hojas y compuestos para operaciones comunes.

---

## Cuándo usar este patrón

Usa **Composite** cuando:

- Quieres representar estructuras **jerárquicas** (árboles), como:
  - Sistemas de archivos (carpetas/archivos)
  - Estructuras organizacionales (departamentos/empleados)
  - Contenidos (módulos/lecciones/recursos)
- Quieres que el cliente trate **elementos simples y compuestos de forma uniforme**.
- Necesitas realizar operaciones recursivas dentro de la jerarquía (sumas, recorridos, búsquedas, etc.).

Evítalo cuando:

- La jerarquía es muy simple y no justifica la complejidad extra.
- La distinción entre “compuesto” y “hoja” es irrelevante para tu modelo.

---

## Beneficios y principios SOLID aplicados

**Beneficios:**

- Permite tratar de forma **uniforme** objetos simples y compuestos.
- Simplifica el código cliente al ocultar la estructura interna del árbol.
- Facilita agregar nuevos tipos de componentes.

**Principios SOLID relacionados:**

- **Single Responsibility Principle (SRP)**  
  Cada clase se enfoca en representar un tipo de componente en la jerarquía, en vez de tener una sola clase enorme que lo hace todo.

- **Open/Closed Principle (OCP)**  
  Puedes agregar nuevos tipos de nodos en la jerarquía sin modificar el código cliente que trabaja con la interfaz `Component`.

- **Liskov Substitution Principle (LSP)**  
  Cualquier `Leaf` o `Composite` debe poder usarse donde se espera un `Component`.

---

## Referencias externas

- [Refactoring Guru – Composite](https://refactoring.guru/design-patterns/composite)
- [Wikipedia – Composite pattern](https://en.wikipedia.org/wiki/Composite_pattern)
- [Head First Design Patterns – Composite](https://www.oreilly.com/library/view/head-first-design/0596007124/)

---

## Estructura en este repositorio

```text
composite/
├── README.md
├── challenge/
│   ├── README.md
│   ├── Main.java
│   └── CourseContent.java   # Implementación con ifs y tipos
└── solution/
    ├── README.md
    ├── Main.java
    ├── CourseComponent.java # Componente base
    ├── Course.java          # Composite raíz
    ├── Module.java          # Composite intermedio
    └── Resource.java        # Leaf
```

Empieza leyendo el [`challenge/README.md`](./challenge/README.md), intenta refactorizar el código por tu cuenta y solo después revisa la carpeta [`solution/`](./solution).