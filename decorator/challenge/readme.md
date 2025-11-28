# Decorator – Challenge

## Objetivo del reto

Refactorizar el código existente para evitar:

- Acumulación de **banderas booleanas** (`withMilk`, `withSugar`, etc.).
- Condicionales repetitivos para calcular precio y descripción.
- Dificultad para extender el sistema con nuevos “extras”.

Usa el patrón **Decorator** para hacer el sistema **extensible**, **modular** y más fácil de mantener.

---

## Contexto

Estás construyendo un pequeño módulo para calcular el **precio de un café** y mostrar su descripción. Por ahora, el sistema soporta:

- Café base
- Leche
- Azúcar

A medida que el negocio crece, van a ir agregando nuevos extras (por ejemplo, canela, crema batida, chocolate, etc.). La implementación actual usa una clase `CoffeeOrder` con varias banderas booleanas y condicionales:

- Si agregas un nuevo extra, tienes que:
  - Agregar un nuevo atributo booleano.
  - Modificar el método `calculatePrice`.
  - Modificar el método `getDescription`.
  - Posiblemente cambiar `Main`.

Esto viola el principio de estar **abierto a extensión, cerrado a modificación (OCP)**.

---

## Código a modificar

Revisa también los archivos `.java` en esta carpeta.

```java
// CoffeeOrder.java (versión simplificada)
public class CoffeeOrder {

    private boolean withMilk;
    private boolean withSugar;

    public CoffeeOrder(boolean withMilk, boolean withSugar) {
        this.withMilk = withMilk;
        this.withSugar = withSugar;
    }

    public double calculatePrice() {
        double price = 5.0; // precio base del café

        if (withMilk) {
            price += 1.0;
        }

        if (withSugar) {
            price += 0.5;
        }

        return price;
    }

    public String getDescription() {
        String description = "Café";

        if (withMilk) {
            description += " con leche";
        }

        if (withSugar) {
            // si ya tenía "con leche", agrega " y azúcar"
            if (withMilk) {
                description += " y azúcar";
            } else {
                description += " con azúcar";
            }
        }

        return description;
    }
}
```

```java
// Main.java
public class Main {
    public static void main(String[] args) {
        CoffeeOrder coffee1 = new CoffeeOrder(true, false);  // café con leche
        CoffeeOrder coffee2 = new CoffeeOrder(true, true);   // café con leche y azúcar
        CoffeeOrder coffee3 = new CoffeeOrder(false, true);  // café con azúcar

        printOrder(coffee1);
        printOrder(coffee2);
        printOrder(coffee3);
    }

    private static void printOrder(CoffeeOrder order) {
        System.out.println(order.getDescription() + " - Precio: $" + order.calculatePrice());
    }
}
```

---

## Instrucciones de refactorización

1. **Identifica el “componente” principal:**
   - ¿Cuál es el concepto central en este sistema? (Pista: “café” o “bebida”).

2. **Diseña la interfaz `Coffee`:**
   - Debe declarar al menos:
     - `double getCost();`
     - `String getDescription();`

3. **Crea el componente concreto:**
   - `SimpleCoffee` como café básico.

4. **Crea un decorador base:**
   - `CoffeeDecorator` que implemente `Coffee` y contenga una referencia a otro `Coffee`.

5. **Crea los decoradores concretos:**
   - `MilkDecorator`
   - `SugarDecorator`
   - Cada uno debe:
     - Modificar el costo (`getCost()`).
     - Modificar la descripción (`getDescription()`).

6. **Refactoriza `Main`:**
   - En lugar de usar `CoffeeOrder` con booleanos, crea combinaciones con decoradores, por ejemplo:
     ```java
     Coffee coffee = new SimpleCoffee();
     coffee = new MilkDecorator(coffee);
     coffee = new SugarDecorator(coffee);
     ```

---

## Preguntas de reflexión

- ¿Qué pasaría si ahora el negocio quiere agregar **crema batida** o **canela**?
- ¿Qué tendrías que cambiar en la versión original basada en booleanos?
- ¿Qué tienes que cambiar ahora con el patrón Decorator?
- ¿Se vuelve más claro o más complejo el código del cliente (`Main`)? ¿Por qué?

---

## Tips de implementación

- Respeta el **Liskov Substitution Principle**: cualquier decorador debe poder usarse donde se espera un `Coffee`.
- Mantén las responsabilidades de cada decorador **muy específicas**:
  - `MilkDecorator` solo debe encargarse de la leche.
  - `SugarDecorator` solo del azúcar.
- Piensa que los decoradores pueden ser **encadenados** en cualquier orden:
  - `new SugarDecorator(new MilkDecorator(new SimpleCoffee()))`
  - `new MilkDecorator(new SugarDecorator(new SimpleCoffee()))`
- Trata de mantener `CoffeeOrder` sólo como ejemplo “malo” en el challenge; la solución ya no deberá depender de él.

---

Cuando termines, compara tu solución con la propuesta en [`../solution`](../solution).