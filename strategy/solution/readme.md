# Strategy – Solution

> ⚠️ **Importante**  
> Si aún no has intentado resolver el reto por tu cuenta, te recomiendo regresar a la carpeta [`challenge`](../challenge) y hacerlo antes de seguir leyendo esta solución.

---

## Principales cambios realizados

1. Se introdujo la interfaz `DiscountStrategy` como **Strategy**.
2. Se crearon las estrategias concretas:
   - `NoDiscountStrategy`
   - `RegularDiscountStrategy`
   - `VipDiscountStrategy`
3. Se refactorizó `PriceCalculator` para que actúe como **Context**:
   - Ya no decide el tipo de descuento con `if/else`.
   - Recibe una `DiscountStrategy` y la utiliza para calcular el total.
4. `Main` ahora:
   - Crea las estrategias correspondientes.
   - Configura el `PriceCalculator` con la estrategia deseada antes de calcular.

---

## Nueva estructura de clases

```text
DiscountStrategy             (interface)
   ↑
   ├── NoDiscountStrategy        (Concrete Strategy)
   ├── RegularDiscountStrategy   (Concrete Strategy)
   └── VipDiscountStrategy       (Concrete Strategy)

PriceCalculator               (Context)
Main                          (Cliente)
```

---

## Ejemplo de uso del Strategy

En la solución, el `Main` se ve así (versión con estrategia pasada al constructor):

```java
public class Main {
    public static void main(String[] args) {
        DiscountStrategy regularStrategy = new RegularDiscountStrategy();
        DiscountStrategy vipStrategy = new VipDiscountStrategy();
        DiscountStrategy noDiscountStrategy = new NoDiscountStrategy();

        PriceCalculator regularCalculator = new PriceCalculator(regularStrategy);
        PriceCalculator vipCalculator = new PriceCalculator(vipStrategy);
        PriceCalculator otherCalculator = new PriceCalculator(noDiscountStrategy);

        double regularTotal = regularCalculator.calculateTotal(100.0);
        double vipTotal = vipCalculator.calculateTotal(100.0);
        double otherTotal = otherCalculator.calculateTotal(100.0);

        System.out.println("Total para cliente REGULAR: " + regularTotal);
        System.out.println("Total para cliente VIP: " + vipTotal);
        System.out.println("Total para otro tipo de cliente: " + otherTotal);
    }
}
```

---

## Salida esperada del programa

Una posible salida:

```text
Total para cliente REGULAR: 95.0
Total para cliente VIP: 90.0
Total para otro tipo de cliente: 100.0
```

---

## Cómo extender la funcionalidad

Supón que ahora quieres agregar un tipo de descuento para empleados (`EMPLOYEE`) del 15%:

1. **Crear una nueva estrategia:**

   ```java
   public class EmployeeDiscountStrategy implements DiscountStrategy {

       @Override
       public double applyDiscount(double amount) {
           return amount * 0.15;
       }
   }
   ```

2. **Usarla en el cliente:**

   ```java
   DiscountStrategy employeeStrategy = new EmployeeDiscountStrategy();
   PriceCalculator employeeCalculator = new PriceCalculator(employeeStrategy);
   double employeeTotal = employeeCalculator.calculateTotal(100.0);
   System.out.println("Total para EMPLOYEE: " + employeeTotal);
   ```

No es necesario modificar:

- `PriceCalculator`
- Las otras estrategias
- Ningún `if/else` de tipos

Esto demuestra el principio **Open/Closed**: agregas comportamiento extendiendo, no modificando.

---

## Lecciones clave

- Strategy te ayuda a reemplazar condicionales de selección de comportamiento por **polimorfismo**.
- Cada algoritmo se convierte en una clase independiente, fácil de probar y extender.
- El contexto (`PriceCalculator`) solo sabe que tiene una estrategia; no necesita conocer los detalles de cada algoritmo concreto.