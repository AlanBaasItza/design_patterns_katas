# Chain of Responsibility – Challenge

## Objetivo del reto

Refactorizar el código existente para:

- Evitar un método `handleRequest` con múltiples `if/else` basados en el nivel de soporte.
- Organizar el procesamiento de solicitudes de soporte en una **cadena de manejadores**.
- Facilitar la extensión del sistema con nuevos niveles sin modificar la lógica principal.

Usa el patrón **Chain of Responsibility** para delegar el manejo de solicitudes a lo largo de una cadena.

---

## Contexto

Estás construyendo un módulo que decide **quién debe atender un ticket de soporte**.  
Cada ticket tiene un nivel de complejidad:

- `1` → nivel 1 (L1) puede manejarlo.
- `2` → nivel 2 (L2) puede manejarlo.
- `3` → nivel 3 (L3) debe manejarlo.
- Cualquier otro → se considera **no soportado**.

La clase `SupportRequestHandler`:

- Recibe una descripción y un nivel.
- Usa condicionales para decidir qué mensaje mostrar.
- Centraliza toda la lógica de decisiones.

Esto hace que:

- Sea difícil agregar nuevos niveles sin modificar `SupportRequestHandler`.
- No exista una forma clara de **reutilizar** la lógica de cada nivel por separado.

---

## Código a modificar

Revisa también los archivos `.java` en esta carpeta.

```java
// SupportRequestHandler.java (versión simplificada)
public class SupportRequestHandler {

    public void handle(String description, int level) {
        if (level == 1) {
            System.out.println("L1: Atendiendo solicitud básica: " + description);
        } else if (level == 2) {
            System.out.println("L2: Atendiendo solicitud intermedia: " + description);
        } else if (level == 3) {
            System.out.println("L3: Atendiendo solicitud compleja/critica: " + description);
        } else {
            System.out.println("Nivel de soporte no soportado para la solicitud: " + description);
        }
    }
}
```

```java
// Main.java
public class Main {
    public static void main(String[] args) {
        SupportRequestHandler handler = new SupportRequestHandler();

        handler.handle("No puedo iniciar sesión", 1);
        handler.handle("La aplicación se cierra inesperadamente", 2);
        handler.handle("Pérdida de datos en producción", 3);
        handler.handle("Petición fuera de alcance", 4);
    }
}
```

---

## Instrucciones de refactorización

1. **Define la clase de solicitud (`SupportRequest`):**
   - Debe encapsular:
     - Descripción (String)
     - Nivel (int)
   - Añade getters para estos campos.

2. **Define una clase base para el manejador (`SupportHandler`):**
   - Debe contener:
     - Una referencia al siguiente manejador en la cadena.
   - Métodos sugeridos:
     ```java
     public void setNext(SupportHandler next);
     public void handle(SupportRequest request);
     ```

3. **Crea manejadores concretos para cada nivel:**
   - `Level1SupportHandler`
   - `Level2SupportHandler`
   - `Level3SupportHandler`

   Cada uno debe:
   - Verificar si **puede** manejar la solicitud (por ejemplo, comprobando el nivel).
   - Si puede:
     - Imprimir un mensaje apropiado.
   - Si no puede:
     - Pasar la solicitud al siguiente manejador en la cadena (si existe).
     - Si no existe siguiente manejador, indicar que la solicitud no puede ser atendida.

4. **Configura la cadena en `Main`:**
   - Crea una instancia de cada nivel de soporte.
   - Configura la cadena, por ejemplo:
     ```java
     SupportHandler l1 = new Level1SupportHandler();
     SupportHandler l2 = new Level2SupportHandler();
     SupportHandler l3 = new Level3SupportHandler();

     l1.setNext(l2);
     l2.setNext(l3);
     ```
   - Crea `SupportRequest` para cada ejemplo y pasa todas al primer manejador (`l1`).

---

## Preguntas de reflexión

- ¿Cómo se comporta el sistema si un nivel **no sabe** manejar la solicitud?
- ¿Qué hay que hacer ahora para agregar un nuevo nivel de soporte (por ejemplo, L0)?
- ¿Quién “decide” finalmente qué manejador procesa la solicitud?
- ¿Crees que esta solución hace el sistema más flexible? ¿Por qué?

---

## Tips de implementación

- Cada manejador debe ser responsable solo de la lógica de su **propio nivel**.
- Asegúrate de **encadenar correctamente** los manejadores; de lo contrario, algunas solicitudes nunca se procesarán.
- Considera qué hacer si se llega al final de la cadena sin encontrar un manejador adecuado:
  - Puedes imprimir un mensaje genérico.
  - O lanzar una excepción (según el contexto).

---

Cuando termines, compara tu solución con la propuesta en [`../solution`](../solution).