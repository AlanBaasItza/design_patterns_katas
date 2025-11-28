# Proxy

## Contexto del problema

Imagina que estás desarrollando un sistema que accede a **imágenes remotas** (por ejemplo, desde una URL).  
Cada imagen puede:

- Tardar en cargarse (porque la descarga es pesada).
- No ser necesaria en todos los casos (quizá solo se muestra al hacer clic).
- Necesitar control de acceso (por ejemplo, solo usuarios premium pueden verla).

Una implementación ingenua podría:

- Cargar la imagen real siempre que se crea el objeto.
- Permitir acceso directo sin ningún tipo de validación.
- Mezclar lógica de carga, de presentación y de seguridad en una misma clase.

Este es un escenario ideal para aplicar el patrón **Proxy**, que permite controlar el acceso a un objeto “real” y añadir comportamiento adicional, como **carga diferida (lazy loading)** o **control de acceso**.

---

## Explicación del patrón

El patrón **Proxy** proporciona un **sustituto o representante** de otro objeto para controlar el acceso a él.  
El proxy implementa la misma interfaz que el objeto real, y se encarga de:

- Crear o inicializar el objeto real bajo demanda.
- Verificar permisos de acceso.
- Registrar logs, cachear resultados, etc.

Estructura típica:

- **Subject (Interface)**: interfaz común para el objeto real y el proxy. (por ejemplo, `Image`).
- **RealSubject**: implementación real que hace el trabajo pesado. (por ejemplo, `RealImage`).
- **Proxy**: controla el acceso al `RealSubject` (por ejemplo, `ProxyImage`).

---

## Cuándo usar este patrón

Usa **Proxy** cuando:

- Quieres **retrasar la carga** de un objeto costoso hasta que realmente se necesite (proxy virtual).
- Quieres agregar **control de acceso** o seguridad (proxy de protección).
- Quieres agregar **cache** o registro de llamadas.
- No quieres que el cliente sepa si está tratando con el objeto real o un sustituto.

Evítalo cuando:

- Añadir otro nivel de indirección complica más de lo que ayuda.
- No hay necesidad de controlar, retrasar o extender el acceso al objeto.

---

## Beneficios y principios SOLID aplicados

**Beneficios:**

- Controlas mejor el acceso a recursos pesados o sensibles.
- Puedes aplicar **lazy loading** sin tocar el código del cliente.
- Permites añadir comportamiento transversal (logging, cache, seguridad) de forma localizada.

**Principios SOLID relacionados:**

- **Single Responsibility Principle (SRP)**  
  Separas la responsabilidad de “hacer el trabajo real” (real subject) de la de “controlar el acceso” (proxy).

- **Open/Closed Principle (OCP)**  
  Puedes extender el comportamiento de acceso sin modificar el objeto real.

- **Dependency Inversion Principle (DIP)**  
  El cliente depende de la abstracción (`Image`), no de la implementación concreta (`RealImage` o `ProxyImage`).

---

## Referencias externas

- [Refactoring Guru – Proxy](https://refactoring.guru/design-patterns/proxy)
- [Wikipedia – Proxy pattern](https://en.wikipedia.org/wiki/Proxy_pattern)
- [Head First Design Patterns – Proxy](https://www.oreilly.com/library/view/head-first-design/0596007124/)

---

## Estructura en este repositorio

```text
proxy/
├── README.md
├── challenge/
│   ├── README.md
│   ├── Main.java
│   └── RemoteImage.java       # Implementación que siempre carga la imagen real
└── solution/
    ├── README.md
    ├── Main.java
    ├── Image.java             # Subject
    ├── RealImage.java         # RealSubject
    └── ProxyImage.java        # Proxy
```

Empieza leyendo el [`challenge/README.md`](./challenge/README.md), intenta refactorizar el código por tu cuenta y solo después revisa la carpeta [`solution/`](./solution).