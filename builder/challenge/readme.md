# Builder – Challenge

## Objetivo del reto

Refactorizar el código existente para evitar el uso de **constructores con muchos parámetros** y hacer la creación de objetos **más legible, segura y mantenible** utilizando el patrón **Builder**.

---

## Contexto

Estás trabajando en un sistema de registro de **órdenes de comida**. El objeto `Order` ha ido creciendo con el tiempo y ahora su constructor tiene demasiados parámetros, algunos opcionales y otros obligatorios.

Esto provoca:

- Dificultad para recordar el orden correcto de los parámetros.
- Altas probabilidades de errores (pasar valores en la posición equivocada).
- Código difícil de leer y mantener.
- Dificultad para agregar nuevos campos sin romper código existente.

---

## Código a modificar

A continuación se muestra el código actual (consulta también los archivos `.java`):

```java
// Order.java (versión simplificada)
public class Order {

    private String mainDish;
    private String sideDish;
    private String drink;
    private String dessert;
    private boolean takeAway;
    private boolean extraSauce;
    private String comments;

    public Order(String mainDish,
                 String sideDish,
                 String drink,
                 String dessert,
                 boolean takeAway,
                 boolean extraSauce,
                 String comments) {
        this.mainDish = mainDish;
        this.sideDish = sideDish;
        this.drink = drink;
        this.dessert = dessert;
        this.takeAway = takeAway;
        this.extraSauce = extraSauce;
        this.comments = comments;
    }

    @Override
    public String toString() {
        return "Order{" +
                "mainDish='" + mainDish + '\'' +
                ", sideDish='" + sideDish + '\'' +
                ", drink='" + drink + '\'' +
                ", dessert='" + dessert + '\'' +
                ", takeAway=" + takeAway +
                ", extraSauce=" + extraSauce +
                ", comments='" + comments + '\'' +
                '}';
    }
}
```

```java
// Main.java
public class Main {
    public static void main(String[] args) {
        Order order1 = new Order(
                "Hamburguesa",
                "Papas fritas",
                "Coca Cola",
                null,
                true,
                false,
                "Sin pepinillos"
        );

        Order order2 = new Order(
                "Pizza",
                null,
                "Agua",
                "Helado",
                false,
                true,
                null
        );

        System.out.println(order1);
        System.out.println(order2);
    }
}
```

---

## Instrucciones de refactorización

1. **Identifica los problemas actuales:**
   - ¿Qué pasa si se agrega un nuevo atributo a `Order`?
   - ¿Es fácil para otro desarrollador entender qué representa cada parámetro cuando se instancia `Order`?

2. **Diseña un Builder para `Order`:**
   - Define qué atributos son obligatorios y cuáles opcionales.
   - Decide si el builder será:
     - Una **clase separada** (`OrderBuilder`), o
     - Una **clase estática interna** de `Order`.

3. **Implementa el patrón Builder:**
   - Aplica una **API fluida** (métodos que retornan el builder).
   - Implementa un método `build()` que retorne una instancia de `Order`.
   - Considera hacer `Order` **inmutable** una vez construido.

4. **Refactoriza `Main.java`:**
   - Reemplaza las instancias de `Order` usando el constructor largo por el builder.
   - Asegúrate de que la salida por consola se mantenga igual o equivalente.

---

## Preguntas de reflexión

- ¿Qué tan fácil es ahora **agregar un nuevo campo** a `Order`?
- ¿Qué tan **legibles** son las nuevas construcciones de objetos comparadas con el constructor original?
- ¿El patrón Builder ayudó a **clarificar la intención** de cada parámetro?

---

## Tips de implementación

- Empieza creando una construcción como esta (ejemplo):

  ```java
  Order order = new OrderBuilder()
          .withMainDish("Hamburguesa")
          .withSideDish("Papas fritas")
          .withDrink("Coca Cola")
          .takeAway(true)
          .extraSauce(false)
          .withComments("Sin pepinillos")
          .build();
  ```

- Asegúrate de que los **parámetros obligatorios** sean claramente identificables (puedes manejarlos en el constructor del builder o en el método `build()`).
- Piensa en la **inmutabilidad**: una vez que el `Order` es creado, idealmente no debería cambiar.

---

Cuando termines, compara tu solución con la propuesta en [`../solution`](../solution).