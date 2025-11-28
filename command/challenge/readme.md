# Command – Challenge

## Objetivo del reto

Refactorizar el código existente para:

- Dejar de llamar métodos del editor directamente desde `Main`.
- Representar cada acción (escribir, limpiar, etc.) como un **objeto comando**.
- Preparar la base para poder implementar **deshacer** (undo) fácilmente.

Usa el patrón **Command** para encapsular acciones del editor de texto.

---

## Contexto

Estás construyendo un **editor de texto muy simple** que soporta:

- Escribir texto al final.
- Limpiar el contenido completo.

La clase `TextEditor` implementa la lógica de negocio:

- Mantiene el contenido del texto.
- Permite escribir y limpiar.

La clase `Main` actúa como si fuera la UI:

- Llama directamente a los métodos del editor.
- Es responsable de decidir qué acción ejecutar y cuándo.

Problemas:

- No hay un concepto de “acción” que pueda guardarse o deshacerse.
- Si quisieras implementar **deshacer**, tendrías que:
  - Replicar/recordar estados de texto.
  - O mezclar toda la lógica en el editor y en `Main`.
- No hay separación clara entre:
  - Quién pide la acción (invoker).
  - Quién ejecuta la acción (receiver).

---

## Código a modificar

Revisa también los archivos `.java` en esta carpeta.

```java
// TextEditor.java (versión simplificada)
public class TextEditor {

    private StringBuilder content = new StringBuilder();

    public void write(String text) {
        content.append(text);
        System.out.println("Escribiendo texto: \"" + text + "\"");
    }

    public void clear() {
        System.out.println("Limpiando todo el texto.");
        content.setLength(0);
    }

    public String getContent() {
        return content.toString();
    }
}
```

```java
// Main.java
public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();

        editor.write("Hola");
        editor.write(" mundo");
        System.out.println("Contenido actual: " + editor.getContent());

        editor.clear();
        System.out.println("Contenido después de limpiar: " + editor.getContent());
    }
}
```

---

## Instrucciones de refactorización

1. **Define la interfaz `Command`:**
   - Al menos debe tener:
     ```java
     void execute();
     ```
   - Opcionalmente, podrías agregar `void undo();` más adelante.

2. **Crea el receptor (`TextEditor`)**  
   - Puedes reutilizar la clase actual como Receiver.
   - No la mezcles con la lógica de los comandos.

3. **Crea comandos concretos:**
   - `WriteTextCommand`:
     - Debe implementar `Command`.
     - Debe tener referencia al `TextEditor` y al `texto` a escribir.
     - En `execute()`, llama a `editor.write(texto)`.
   - `ClearTextCommand`:
     - Debe tener referencia al `TextEditor`.
     - En `execute()`, llama a `editor.clear()`.

4. **Crea un `CommandInvoker`:**
   - Esta clase representará al “invocador” (por ejemplo, un botón o controlador).
   - Métodos sugeridos:
     ```java
     public void executeCommand(Command command);
     ```
   - Opcionalmente, mantén una **pila/lista de comandos ejecutados** para implementar un deshacer simple.

5. **Refactoriza `Main`:**
   - En lugar de llamar directamente a `editor.write` y `editor.clear`, crea comandos y pásalos al invocador.
   - Ejemplo:
     ```java
     TextEditor editor = new TextEditor();
     CommandInvoker invoker = new CommandInvoker();

     Command writeHello = new WriteTextCommand(editor, "Hola");
     Command writeWorld = new WriteTextCommand(editor, " mundo");
     Command clear = new ClearTextCommand(editor);

     invoker.executeCommand(writeHello);
     invoker.executeCommand(writeWorld);
     System.out.println("Contenido actual: " + editor.getContent());

     invoker.executeCommand(clear);
     System.out.println("Contenido después de limpiar: " + editor.getContent());
     ```

---

## Preguntas de reflexión

- ¿Qué parte del código ahora representa claramente “una acción”?
- ¿Dónde podrías agregar la lógica de **deshacer**?
  - ¿En el comando, en el invocador o en ambos?
- ¿Qué pasaría si quisieras registrar todas las acciones en un log o ejecutar una “macro” de comandos?

---

## Tips de implementación

- El **receiver** (`TextEditor`) no debe saber que hay comandos ni invocadores.
- El **invocador** no debe saber qué hace el comando internamente, solo debe llamar a `execute()`.
- Los comandos pueden guardar el estado necesario para luego implementar un posible `undo()`.

---

Cuando termines, compara tu solución con la propuesta en [`../solution`](../solution).