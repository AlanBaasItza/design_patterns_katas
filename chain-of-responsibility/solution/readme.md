# Chain of Responsibility – Solution

> ⚠️ **Importante**  
> Si aún no has intentado resolver el reto por tu cuenta, te recomiendo regresar a la carpeta [`challenge`](../challenge) y hacerlo antes de seguir leyendo esta solución.

---

## Principales cambios realizados

1. Se creó `RegistrationRequest` para encapsular los datos del registro (`email`, `password`).
2. Se definió la interfaz `Handler` y la clase abstracta `BaseHandler`:
   - Manejan la cadena y el pasaje de la solicitud al siguiente manejador.
3. Se dividió la validación en handlers concretos:
   - `EmailNotEmptyHandler`
   - `EmailFormatHandler`
   - `PasswordLengthHandler`
   - `UserExistsHandler`
4. `Main` ahora:
   - Construye y configura la cadena de handlers.
   - Envía la solicitud solo al **primer handler**.
   - No conoce los detalles de cada validación interna.

---

## Nueva estructura de clases

```text
RegistrationRequest      (DTO de la solicitud)

Handler                  (interface)
BaseHandler              (abstract class)
   ↑
   ├── EmailNotEmptyHandler
   ├── EmailFormatHandler
   ├── PasswordLengthHandler
   └── UserExistsHandler

Main                     (cliente que arma la cadena y envía solicitudes)
```

---

## Ejemplo de uso de la Chain of Responsibility

En la solución, `Main` se ve así:

```java
public class Main {
    public static void main(String[] args) {
        Handler handler = new EmailNotEmptyHandler();
        handler
            .setNext(new EmailFormatHandler())
            .setNext(new PasswordLengthHandler())
            .setNext(new UserExistsHandler());

        System.out.println("Caso 1: datos válidos");
        handler.handle(new RegistrationRequest("user@example.com", "password123"));
        System.out.println();

        System.out.println("Caso 2: email vacío");
        handler.handle(new RegistrationRequest("", "password123"));
        System.out.println();

        System.out.println("Caso 3: email sin @");
        handler.handle(new RegistrationRequest("userexample.com", "password123"));
        System.out.println();

        System.out.println("Caso 4: contraseña corta");
        handler.handle(new RegistrationRequest("user@example.com", "short"));
        System.out.println();

        System.out.println("Caso 5: usuario ya existente");
        handler.handle(new RegistrationRequest("taken@example.com", "password123"));
    }
}
```

---

## Salida esperada del programa

Una posible salida:

```text
Caso 1: datos válidos
Registro válido.

Caso 2: email vacío
Error: el email no puede estar vacío.

Caso 3: email sin @
Error: el email no tiene un formato válido.

Caso 4: contraseña corta
Error: la contraseña debe tener al menos 8 caracteres.

Caso 5: usuario ya existe
Error: el usuario ya existe.
```

*(La cadena se detiene en el primer error; solo cuando todo pasa correctamente se imprime “Registro válido”.)*

---

## Cómo extender la funcionalidad

Supón que quieres agregar una validación de **complejidad de contraseña** (debe contener al menos un número):

1. **Crear un nuevo handler:**

   ```java
   public class PasswordComplexityHandler extends BaseHandler {

       @Override
       public boolean handle(RegistrationRequest request) {
           String password = request.getPassword();
           if (password == null || !password.matches(".*\\d.*")) {
               System.out.println("Error: la contraseña debe contener al menos un número.");
               return false;
           }
           return handleNext(request);
       }
   }
   ```

2. **Insertarlo en la cadena:**

   ```java
   Handler handler = new EmailNotEmptyHandler();
   handler
       .setNext(new EmailFormatHandler())
       .setNext(new PasswordLengthHandler())
       .setNext(new PasswordComplexityHandler())
       .setNext(new UserExistsHandler());
   ```

No necesitas modificar las otras clases existentes. Esto muestra el **Open/Closed Principle** en acción.

---

## Lecciones clave

- Chain of Responsibility ayuda a distribuir responsabilidades de validación/manejo entre varias clases pequeñas.
- Hace que la secuencia de pasos sea **configurable** y fácil de cambiar.
- Cada handler se puede probar de forma aislada y reutilizarse en diferentes cadenas.