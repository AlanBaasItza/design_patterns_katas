# Facade

## Contexto del problema

Imagina que estás construyendo un sistema para **reproducir películas online**.  
Cada vez que el usuario hace clic en “Reproducir película”, el sistema debe:

- Autenticar al usuario.
- Verificar su suscripción.
- Cargar la película.
- Configurar el reproductor de video.
- Registrar el historial de reproducción.

En una implementación ingenua, el código cliente (por ejemplo, `Main`) termina llamando directamente a múltiples servicios:

- `AuthService`
- `SubscriptionService`
- `MovieService`
- `PlayerService`
- `HistoryService`

Esto provoca:

- Código cliente **muy acoplado** a muchos subsistemas.
- Larga secuencia de llamadas que se repiten en varios lugares.
- Dificultad para cambiar la lógica interna (por ejemplo, cambiar cómo se valida la suscripción) sin tocar todos los clientes.

Este escenario es ideal para aplicar el patrón **Facade**.

---

## Explicación del patrón

El patrón **Facade** proporciona una **interfaz unificada y sencilla** a un conjunto de interfaces de un subsistema.  
La fachada define una **API de alto nivel** que hace más fácil el uso del subsistema para los clientes.

Estructura típica:

- **Subsystem Classes**: clases que realizan el trabajo real (auth, base de datos, reproductor, etc.).
- **Facade**: clase que expone métodos simples que encapsulan la complejidad de coordinar las clases del subsistema.

---

## Cuándo usar este patrón

Usa **Facade** cuando:

- Tienes un subsistema complejo con muchas clases y relaciones.
- Quieres **simplificar** el uso del subsistema para la mayor parte de los clientes.
- Quieres **reducir el acoplamiento** entre el código cliente y las clases internas del subsistema.
- Quieres tener un “punto de entrada” claro a un conjunto de funcionalidades.

Evítalo cuando:

- El subsistema es muy pequeño y simple (la fachada podría ser innecesaria).
- Necesitas exponer muchas operaciones muy específicas (la fachada puede volverse demasiado grande y perder claridad).

---

## Beneficios y principios SOLID aplicados

**Beneficios:**

- Simplifica el uso de sistemas complejos.
- Reduce el acoplamiento entre el cliente y las clases internas.
- Centraliza la lógica de orquestación de varias operaciones.

**Principios SOLID relacionados:**

- **Single Responsibility Principle (SRP)**  
  La fachada asume la responsabilidad de **coordinar** llamadas a varias clases, mientras que cada subsistema mantiene su propia responsabilidad.

- **Open/Closed Principle (OCP)**  
  Puedes extender la fachada o el subsistema sin modificar el código cliente que ya usa la interfaz simplificada.

- **Dependency Inversion Principle (DIP)**  
  Los clientes dependen de una **abstracción de alto nivel** (la fachada) en lugar de depender de muchas clases concretas del subsistema.

---

## Referencias externas

- [Refactoring Guru – Facade](https://refactoring.guru/design-patterns/facade)
- [Wikipedia – Facade pattern](https://en.wikipedia.org/wiki/Facade_pattern)
- [Head First Design Patterns – Facade](https://www.oreilly.com/library/view/head-first-design/0596007124/)

---

## Estructura en este repositorio

```text
facade/
├── README.md
├── challenge/
│   ├── README.md
│   ├── Main.java
│   ├── AuthService.java
│   ├── SubscriptionService.java
│   ├── MovieService.java
│   ├── PlayerService.java
│   └── HistoryService.java
└── solution/
    ├── README.md
    ├── Main.java
    ├── MovieStreamingFacade.java  # Fachada
    ├── AuthService.java
    ├── SubscriptionService.java
    ├── MovieService.java
    ├── PlayerService.java
    └── HistoryService.java
```

Empieza leyendo el [`challenge/README.md`](./challenge/README.md), intenta refactorizar el código por tu cuenta y solo después revisa la carpeta [`solution/`](./solution).