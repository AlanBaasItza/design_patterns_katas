# Composite – Solution

> ⚠️ **Importante**  
> Si aún no has intentado resolver el reto por tu cuenta, te recomiendo regresar a la carpeta [`challenge`](../challenge) y hacerlo antes de seguir leyendo esta solución.

---

## Principales cambios realizados

1. Se eliminó el uso del campo `type` en `CourseContent` para distinguir entre curso, módulo y recurso.
2. Se introdujo la abstracción `CourseComponent` como **componente base** de la jerarquía.
3. Se crearon clases concretas:
   - `Course` como raíz de la jerarquía.
   - `Module` como contenedor intermedio.
   - `Resource` como hoja sin hijos.
4. La lógica de:
   - Cálculo de duración total (`getTotalDuration`).
   - Impresión de la estructura (`print`).
   se distribuyó entre los componentes, usando **recursión** en los compuestos.
5. El código cliente (`Main`) ahora trabaja solo con la interfaz común `CourseComponent`, sin condicionales de tipo.

---

## Nueva estructura de clases

```text
CourseComponent          (abstract)
   ↑
   ├── Course            (composite raíz)
   ├── Module            (composite intermedio)
   └── Resource          (leaf)
```

---

## Ejemplo de uso del Composite

Ahora el código cliente crea la estructura del curso así:

```java
CourseComponent course = new Course("Curso de Patrones de Diseño");

CourseComponent module1 = new Module("Introducción");
CourseComponent module2 = new Module("Patrones Estructurales");

CourseComponent resource1 = new Resource("Video: ¿Qué son los patrones?", 10);
CourseComponent resource2 = new Resource("PDF: Resumen de patrones", 5);
CourseComponent resource3 = new Resource("Video: Composite", 15);

module1.add(resource1);
module1.add(resource2);

module2.add(resource3);

course.add(module1);
course.add(module2);
```

Y luego:

```java
System.out.println("Contenido del curso:");
course.print("");

System.out.println("\nDuración total del curso: " +
        course.getTotalDuration() + " minutos");
```

---

## Salida esperada del programa

Una posible salida:

```text
Contenido del curso:
Curso: Curso de Patrones de Diseño (0 min)
  Módulo: Introducción (0 min)
    Recurso: Video: ¿Qué son los patrones? (10 min)
    Recurso: PDF: Resumen de patrones (5 min)
  Módulo: Patrones Estructurales (0 min)
    Recurso: Video: Composite (15 min)

Duración total del curso: 30 minutos
```

*(El formato de texto exacto puede variar según tu implementación de `print()`.)*

---

## Cómo extender la funcionalidad

Si más adelante quieres agregar un nuevo tipo de componente, por ejemplo `Section` (secciones dentro de un módulo):

1. **Crear una nueva clase que extienda `CourseComponent`:**

   ```java
   public class Section extends CourseComponent {

       private List<CourseComponent> children = new ArrayList<>();

       public Section(String title) {
           super(title, 0);
       }

       @Override
       public void add(CourseComponent component) {
           children.add(component);
       }

       @Override
       public int getTotalDuration() {
           int total = 0;
           for (CourseComponent child : children) {
               total += child.getTotalDuration();
           }
           return total;
       }

       @Override
       public void print(String prefix) {
           System.out.println(prefix + "Sección: " + getTitle() + " (" + getDurationInMinutes() + " min)");
           for (CourseComponent child : children) {
               child.print(prefix + "  ");
           }
       }
   }
   ```

2. **Usarla en el cliente** sin cambiar el código existente que ya trabaja con `CourseComponent`.

Esto muestra el principio **Open/Closed** en acción: extendemos el sistema con nuevos tipos de componentes sin modificar los ya existentes.

---

## Lecciones clave

- Composite es excelente para representar **estructuras jerárquicas** complejas.
- Permite tratar de forma uniforme **objetos simples y compuestos**.
- Centraliza la lógica recursiva dentro de la jerarquía, haciendo el código cliente mucho más sencillo.