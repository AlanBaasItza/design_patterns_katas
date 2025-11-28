# Builder

## Contexto del problema

Imagina que estás construyendo un sistema para registrar **órdenes de comida** en una aplicación de entrega a domicilio. Cada **Orden** puede tener muchos campos opcionales:

- Tipo de plato principal
- Guarnición
- Bebida
- Postre
- Comentarios del cliente
- Opciones especiales (sin sal, vegano, etc.)

Muy pronto el código se llena de:

- Constructores con muchos parámetros (algunos opcionales, otros obligatorios).
- Código difícil de leer:
  ```java
  Order order = new Order("Hamburguesa", true, false, null, "Coca Cola", null, "Sin pepinillos");
  ```
- Problemas para mantener y extender cuando se agregan nuevos campos.

Este es un ejemplo típico donde el patrón **Builder** puede ayudar.

---

## Explicación del patrón

El patrón **Builder** separa la **construcción** de un objeto complejo de su **representación final**, permitiendo:

- Crear objetos paso a paso.
- Usar una interfaz fluida y legible.
- Manejar múltiples configuraciones sin explotar el número de constructores o sobrecargas.

Estructura típica:

- **Product**: la clase del objeto complejo (por ejemplo, `Order`).
- **Builder**: define la interfaz para construir el objeto paso a paso (por ejemplo, `OrderBuilder`).
- **Concrete Builder**: implementación concreta del builder.
- **Director** (opcional): orquesta el orden de construcción.

---

## Cuándo usar este patrón

Usa **Builder** cuando:

- Tu clase tiene **muchos parámetros**, especialmente si varios son opcionales.
- Quieres evitar **constructores telescópicos**.
- Quieres crear diferentes **representaciones del mismo objeto** (distintas configuraciones).
- Quieres hacer el código de creación más **legible** y **auto-documentado**.

No es tan útil cuando:

- El objeto es muy simple y tiene pocos campos.
- No hay combinaciones complejas de parámetros.

---

## Beneficios y principios SOLID aplicados

**Beneficios:**

- Mejora la legibilidad de la creación de objetos.
- Reduce errores al construir objetos con muchos parámetros.
- Facilita agregar nuevos campos sin romper código existente.

**Principios SOLID relacionados:**

- **Single Responsibility Principle (SRP)**  
  Separas la *lógica de construcción* del objeto de la lógica de negocio de la clase `Order`.

- **Open/Closed Principle (OCP)**  
  Puedes agregar nuevos tipos de builder o nuevas formas de construcción sin modificar el código cliente.

- **Interface Segregation Principle (ISP)** (según implementación)  
  Puedes definir interfaces específicas para la construcción paso a paso.

---

## Referencias externas

- [Refactoring Guru – Builder](https://refactoring.guru/design-patterns/builder)
- [Wikipedia – Builder pattern](https://en.wikipedia.org/wiki/Builder_pattern)
- [Effective Java – Item: Consider a builder when faced with many constructor parameters](https://learning.oreilly.com/library/view/effective-java-3rd/9780134686097/)

---

## Estructura en este repositorio

```text
builder/
├── README.md
├── challenge/
│   ├── README.md
│   ├── Main.java
│   └── Order.java              # Clase con constructor “telescópico”
└── solution/
    ├── README.md
    ├── Main.java
    ├── Order.java              # Inmutable, con builder interno o externo
    └── OrderBuilder.java       # Implementación del patrón Builder
```

Empieza leyendo el [`challenge/README.md`](./challenge/README.md), intenta refactorizar el código por tu cuenta y solo después revisa la carpeta [`solution/`](./solution).