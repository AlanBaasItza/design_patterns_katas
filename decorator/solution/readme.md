# Decorator – Solution

> ⚠️ **Importante**  
> Si aún no has intentado resolver el reto por tu cuenta, te recomiendo regresar a la carpeta [`challenge`](../challenge) y hacerlo antes de seguir leyendo esta solución.

---

## Principales cambios realizados

1. Se introdujo una interfaz `Coffee` que representa el **componente** principal.
2. Se creó la clase `SimpleCoffee` como implementación básica del componente.
3. Se añadió la clase abstracta `CoffeeDecorator`, que implementa `Coffee` y contiene una referencia a otro `Coffee`.
4. Se crearon decoradores concretos:
   - `MilkDecorator` para añadir leche.
   - `SugarDecorator` para añadir azúcar.
5. Se reemplazó el uso de la clase `CoffeeOrder` con booleanos en `Main` por **combinaciones de decoradores** sobre `Coffee`.

---

## Nueva estructura de clases

```text
Coffee          (interface)
  ↑
  ├── SimpleCoffee         (componente concreto)
  └── CoffeeDecorator      (decorador base, abstracto)
       ├── MilkDecorator   (decorador concreto)
       └── SugarDecorator  (decorador concreto)
```

---

## Ejemplo de uso del Decorator

Ahora el código cliente crea cafés combinando decoradores:

```java
Coffee coffee1 = new SimpleCoffee();                     // café simple
coffee1 = new MilkDecorator(coffee1);                    // café con leche

Coffee coffee2 = new SimpleCoffee();                     // café simple
coffee2 = new MilkDecorator(coffee2);                    // con leche
coffee2 = new SugarDecorator(coffee2);                   // y azúcar

Coffee coffee3 = new SimpleCoffee();                     // café simple
coffee3 = new SugarDecorator(coffee3);                   // con azúcar
```

Cada decorador añade su propio costo y modifica la descripción.

---

## Salida esperada del programa

Un ejemplo de salida posible:

```text
Café simple con leche - Precio: $6.0
Café simple con leche con azúcar - Precio: $6.5
Café simple con azúcar - Precio: $5.5
```

*(Los textos exactos pueden variar según tu implementación de `getDescription`.)*

---

## Cómo extender la funcionalidad

Supón que ahora el negocio quiere agregar **canela**:

1. **Crear un nuevo decorador:**

   ```java
   public class CinnamonDecorator extends CoffeeDecorator {

       public CinnamonDecorator(Coffee coffee) {
           super(coffee);
       }

       @Override
       public double getCost() {
           return super.getCost() + 0.7;
       }

       @Override
       public String getDescription() {
           return super.getDescription() + " con canela";
       }
   }
   ```

2. **Usarlo en el cliente:**

   ```java
   Coffee specialCoffee = new CinnamonDecorator(
                               new MilkDecorator(
                                   new SimpleCoffee()
                               )
                           );
   ```

3. **No necesitas modificar** `SimpleCoffee`, `CoffeeDecorator`, `MilkDecorator`, `SugarDecorator` ni código existente.

Esto muestra claramente el principio **Open/Closed**: agregas nuevas funcionalidades mediante nuevas clases, sin cambiar las existentes.

---

## Lecciones clave

- El patrón Decorator evita la explosión de subclases para cada combinación posible de funcionalidades.
- Permite **añadir responsabilidades dinámicamente** envolviendo objetos existentes.
- Es especialmente útil cuando tienes muchas **opciones de configuración** que pueden combinarse libremente (como toppings, filtros, estilos, etc.).