# Composite – Challenge

## Objetivo del reto

Refactorizar el código existente para evitar:

- Uso de strings o enums para diferenciar tipos de contenido.
- Lógica condicional (`if/else` o `switch`) repetida para operaciones comunes.
- Código cliente que debe conocer la estructura interna de la jerarquía.

Usa el patrón **Composite** para representar el contenido de un curso como una **estructura de árbol** donde módulos, lecciones y recursos puedan ser tratados de forma uniforme.

---

## Contexto

Estás construyendo un módulo para manejar el **contenido de un curso online**. Por ahora, el curso puede contener:

- Módulos (por ejemplo, “Introducción”, “Patrones de Diseño”)
- Lecciones
- Recursos individuales (videos, PDFs, quizzes)

La implementación actual usa una clase `CourseContent` con un atributo `type` para distinguir entre:

- `"COURSE"`
- `"MODULE"`
- `"RESOURCE"`

Cada instancia de `CourseContent`:

- Tiene una lista de hijos (aunque los recursos no deberían tener hijos).
- Tiene una duración (por ejemplo, minutos).
- Usa condicionales para saber qué hacer según el tipo.

Esto hace que:

- El código para **calcular la duración total** del curso sea complejo y verboso.
- El código para **imprimir la estructura** del curso tenga muchos `if/else`.
- Sea fácil cometer errores al manipular hijos de tipos que no deberían tenerlos.

---

## Código a modificar

Revisa también los archivos `.java` en esta carpeta.

```java
// CourseContent.java (versión simplificada)
import java.util.ArrayList;
import java.util.List;

public class CourseContent {

    private String title;
    private String type; // "COURSE", "MODULE", "RESOURCE"
    private int durationInMinutes;
    private List<CourseContent> children = new ArrayList<>();

    public CourseContent(String title, String type, int durationInMinutes) {
        this.title = title;
        this.type = type;
        this.durationInMinutes = durationInMinutes;
    }

    public void addChild(CourseContent child) {
        if ("RESOURCE".equals(this.type)) {
            System.out.println("No se pueden agregar hijos a un recurso: " + title);
            return;
        }
        children.add(child);
    }

    public int getTotalDuration() {
        if ("RESOURCE".equals(type)) {
            return durationInMinutes;
        }

        int total = 0;
        for (CourseContent child : children) {
            total += child.getTotalDuration();
        }
        return total;
    }

    public void print(String prefix) {
        System.out.println(prefix + type + ": " + title + " (" + durationInMinutes + " min)");

        for (CourseContent child : children) {
            child.print(prefix + "  ");
        }
    }
}
```

```java
// Main.java
public class Main {
    public static void main(String[] args) {
        CourseContent course = new CourseContent("Curso de Patrones de Diseño", "COURSE", 0);

        CourseContent module1 = new CourseContent("Introducción", "MODULE", 0);
        CourseContent module2 = new CourseContent("Patrones Estructurales", "MODULE", 0);

        CourseContent resource1 = new CourseContent("Video: ¿Qué son los patrones?", "RESOURCE", 10);
        CourseContent resource2 = new CourseContent("PDF: Resumen de patrones", "RESOURCE", 5);
        CourseContent resource3 = new CourseContent("Video: Composite", "RESOURCE", 15);

        module1.addChild(resource1);
        module1.addChild(resource2);

        module2.addChild(resource3);

        course.addChild(module1);
        course.addChild(module2);

        System.out.println("Contenido del curso:");
        course.print("");

        System.out.println("\nDuración total del curso: " +
                course.getTotalDuration() + " minutos");
    }
}
```

---

## Instrucciones de refactorización

1. **Identifica el “componente” común:**
   - ¿Qué tienen en común el curso, el módulo y el recurso?
   - Pista: todos tienen:
     - Un título
     - Una duración (directa o calculada)
     - Posible contenido hijo (en algunos casos)

2. **Define una interfaz o clase abstracta `CourseComponent`:**
   - Métodos sugeridos:
     - `String getTitle()`
     - `int getDurationInMinutes()`
     - `int getTotalDuration()`
     - `void print(String prefix)`
   - Métodos para manejo de hijos pueden estar por defecto vacíos o lanzar excepción:
     - `void add(CourseComponent component)`
     - `void remove(CourseComponent component)`

3. **Crea las clases concretas:**
   - `Course` (raíz compuesta)
   - `Module` (compuesto intermedio)
   - `Resource` (hoja)

4. **Mueve la lógica de duración total y de impresión recursiva a los compuestos:**
   - `Course` y `Module` deben contener una lista de `CourseComponent`.
   - `Resource` no debe aceptar hijos.

5. **Refactoriza `Main`:**
   - En lugar de usar `CourseContent` con `type`, utiliza:
     - `Course`
     - `Module`
     - `Resource`

---

## Preguntas de reflexión

- ¿Qué tanto se simplificó el código cliente después de aplicar Composite?
- ¿Qué pasaría si quisieras agregar un nuevo tipo de componente, por ejemplo `Section` dentro de `Module`?
- ¿Es más fácil o más difícil recorrer la estructura ahora?
- ¿Dónde se concentra ahora la lógica recursiva?

---

## Tips de implementación

- Usa una interfaz o clase abstracta común (`CourseComponent`) para permitir que todos los tipos se traten de la misma forma.
- En las hojas (`Resource`), los métodos de manejo de hijos (`add`, `remove`) pueden:
  - No hacer nada, o
  - Lanzar una `UnsupportedOperationException`.
- En los compuestos (`Course`, `Module`) usa una lista de `CourseComponent` para almacenar hijos.
- Delegar la recursividad:
  - `getTotalDuration()` en compuestos debe **sumar** la duración total de sus hijos.
  - `print()` en compuestos debe imprimir su propia información y luego llamar a `print()` en cada hijo.

---

Cuando termines, compara tu solución con la propuesta en [`../solution`](../solution).