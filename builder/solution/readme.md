# Builder – Solution

> ⚠️ **Importante**  
> Si aún no has intentado resolver el reto por tu cuenta, te recomiendo regresar a la carpeta [`challenge`](../challenge) y hacerlo antes de seguir leyendo esta solución.

---

## Principales cambios realizados

1. **Se eliminó el constructor “telescópico”** con muchos parámetros en `Order`.
2. **Se introdujo la clase `OrderBuilder`** para construir instancias de `Order` paso a paso.
3. Se mejoró la **legibilidad** de la creación de órdenes mediante una API fluida.
4. Se facilitó la **extensibilidad**: agregar nuevos campos ya no requiere modificar todas las llamadas al constructor.
5. Se preparó `Order` para ser **más inmutable** (según la implementación que adoptes en tu solución).

---

## Ejemplo de uso del Builder

Ahora el código cliente (`Main.java`) luce así:

```java
Order order1 = new OrderBuilder()
        .withMainDish("Hamburguesa")
        .withSideDish("Papas fritas")
        .withDrink("Coca Cola")
        .takeAway(true)
        .extraSauce(false)
        .withComments("Sin pepinillos")
        .build();

Order order2 = new OrderBuilder()
        .withMainDish("Pizza")
        .withDrink("Agua")
        .withDessert("Helado")
        .extraSauce(true)
        .build();
```

Esto hace más evidente qué valor corresponde a qué atributo, reduciendo errores y mejorando la claridad.

---

## Salida esperada del programa

Ejemplo de salida:

```text
Order{mainDish='Hamburguesa', sideDish='Papas fritas', drink='Coca Cola', dessert='null', takeAway=true, extraSauce=false, comments='Sin pepinillos'}
Order{mainDish='Pizza', sideDish='null', drink='Agua', dessert='Helado', takeAway=false, extraSauce=true, comments='null'}
```

*(El formato exacto puede variar ligeramente dependiendo de tu implementación de `toString`.)*

---

## Cómo extender la funcionalidad

Al agregar un nuevo atributo, por ejemplo `boolean priorityDelivery`:

1. **Modificar `Order`:**
   - Agrega el nuevo campo.
   - Inclúyelo en el constructor usado por el builder.
   - Actualiza `toString()` si es necesario.

2. **Modificar `OrderBuilder`:**
   - Agrega un nuevo campo `private boolean priorityDelivery;`
   - Crea un método fluido:
     ```java
     public OrderBuilder priorityDelivery(boolean priorityDelivery) {
         this.priorityDelivery = priorityDelivery;
         return this;
     }
     ```
   - Pasa el nuevo campo al constructor de `Order` en `build()`.

3. **No es necesario cambiar todo el código cliente**, ya que el builder oculta los detalles de construcción.

---

## Lecciones clave

- Builder es muy útil para **evitar constructores con muchos parámetros**.
- Ayuda a que el código que crea objetos complejos sea **auto-documentado**.
- Facilita aplicar principios **SOLID**, especialmente SRP y OCP.