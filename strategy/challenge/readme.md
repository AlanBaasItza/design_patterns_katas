# Strategy – Challenge

## Objetivo del reto

Refactorizar el código existente para:

- Eliminar los `if/else` basados en el tipo de cliente.
- Hacer que los distintos **algoritmos de descuento** sean intercambiables.
- Facilitar la extensión del sistema con nuevos tipos de descuento sin modificar el código central.

Usa el patrón **Strategy** para encapsular las diferentes formas de calcular el descuento.

---

## Contexto

Estás desarrollando un módulo que calcula el **precio final** de un pedido.  
El cálculo actual depende del tipo de cliente:

- `REGULAR`: obtiene un 5% de descuento.
- `VIP`: obtiene un 10% de descuento.
- Cualquier otro tipo: sin descuento.

La clase `PriceCalculator`:

- Recibe un `customerType` como `String`.
- Usa `if/else` para seleccionar el cálculo de descuento.
- Es responsable tanto de la lógica de **cálculo base** como de la **elección del algoritmo de descuento**.

Esto hace que:

- Sea difícil agregar un nuevo tipo de descuento (por ejemplo, `EMPLOYEE` con 15%) sin modificar `PriceCalculator`.
- No puedas reutilizar las estrategias de descuento en otros contextos sin duplicar código.

---

## Código a modificar

Revisa también los archivos `.java` en esta carpeta.

```java
// PriceCalculator.java (versión simplificada)
public class PriceCalculator {

    public double calculateTotal(double amount, String customerType) {
        double discount = 0.0;

        if ("REGULAR".equalsIgnoreCase(customerType)) {
            discount = amount * 0.05;
        } else if ("VIP".equalsIgnoreCase(customerType)) {
            discount = amount * 0.10;
        } else {
            discount = 0.0;
        }

        return amount - discount;
    }
}
```

```java
// Main.java
public class Main {
    public static void main(String[] args) {
        PriceCalculator calculator = new PriceCalculator();

        double regularTotal = calculator.calculateTotal(100.0, "REGULAR");
        double vipTotal = calculator.calculateTotal(100.0, "VIP");
        double otherTotal = calculator.calculateTotal(100.0, "OTHER");

        System.out.println("Total para cliente REGULAR: " + regularTotal);
        System.out.println("Total para cliente VIP: " + vipTotal);
        System.out.println("Total para otro tipo de cliente: " + otherTotal);
    }
}
```

---

## Instrucciones de refactorización

1. **Define la interfaz de estrategia (`DiscountStrategy`):**
   - Debe tener al menos un método:
     ```java
     double applyDiscount(double amount);
     ```

2. **Crea las estrategias concretas:**
   - `NoDiscountStrategy`: no aplica ningún descuento.
   - `RegularDiscountStrategy`: aplica el 5% de descuento.
   - `VipDiscountStrategy`: aplica el 10% de descuento.

3. **Refactoriza `PriceCalculator` para que sea el contexto:**
   - En lugar de recibir un `String customerType`, debe:
     - Recibir una instancia de `DiscountStrategy` (por ejemplo, por constructor o setter), o
     - Tener un método que reciba la estrategia explícitamente.
   - Usar la estrategia para calcular el descuento.

4. **Refactoriza `Main`:**
   - Crea diferentes instancias de estrategia:
     ```java
     DiscountStrategy regularStrategy = new RegularDiscountStrategy();
     DiscountStrategy vipStrategy = new VipDiscountStrategy();
     DiscountStrategy noDiscountStrategy = new NoDiscountStrategy();
     ```
   - Pasa la estrategia correspondiente al contexto `PriceCalculator`.

   Por ejemplo:

   ```java
   PriceCalculator calculator = new PriceCalculator(regularStrategy);
   double regularTotal = calculator.calculateTotal(100.0);
   ```

   O bien:

   ```java
   double regularTotal = calculator.calculateTotal(100.0, regularStrategy);
   ```

---

## Preguntas de reflexión

- ¿Qué ocurre si ahora quieres agregar un descuento `EMPLOYEE` del 15%?
  - ¿Dónde harías los cambios en la versión original?
  - ¿Qué necesitas cambiar en la versión con Strategy?
- ¿Es más fácil probar cada algoritmo de descuento por separado?
- ¿Cómo cambiarías la estrategia en tiempo de ejecución (por ejemplo, según una configuración)?

---

## Tips de implementación

- Mantén las estrategias **pequeñas y específicas**: cada una solo debe encargarse de su algoritmo.
- El contexto (`PriceCalculator`) debe depender de la **abstracción** (`DiscountStrategy`), nunca de implementaciones concretas.
- Puedes diseñar `PriceCalculator` de dos formas:
  - Inyectando la estrategia en el constructor.
  - Pasando la estrategia como parámetro en cada llamada a `calculateTotal`.

---

Cuando termines, compara tu solución con la propuesta en [`../solution`](../solution).