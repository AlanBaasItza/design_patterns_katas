# Command – Solution

> ⚠️ **Importante**  
> Si aún no has intentado resolver el reto por tu cuenta, te recomiendo regresar a la carpeta [`challenge`](../challenge) y hacerlo antes de seguir leyendo esta solución.

---

## Principales cambios realizados

1. Se introdujo la interfaz `Command` que representa una **acción ejecutable**.
2. Se reutilizó `TextEditor` como **Receiver**:
   - Contiene solo la lógica de negocio (escritura y limpieza de texto).
3. Se crearon comandos concretos:
   - `WriteTextCommand`
   - `ClearTextCommand`
4. Se creó la clase `CommandInvoker` como **Invoker**:
   - Ejecuta comandos.
   - Mantiene un historial simple para permitir **deshacer** la última operación (demostración básica).
5. `Main` ahora:
   - Crea instancias de comando.
   - Las envía al invocador para su ejecución.

---

## Nueva estructura de clases

```text
Command              (interface)
   ↑
   ├── WriteTextCommand   (Concrete Command)
   └── ClearTextCommand   (Concrete Command)

TextEditor          (Receiver)
CommandInvoker      (Invoker)
Main                (Cliente)
```

---

## Ejemplo de uso del Command

En la solución, el `Main` se ve así:

```java
public class Main {
    public static void main(String[] args) {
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

        // Deshacer la última operación (limpiar)
        System.out.println("\nDeshaciendo última operación...");
        invoker.undoLastCommand();
        System.out.println("Contenido después de deshacer: " + editor.getContent());
    }
}
```

---

## Salida esperada del programa

Una posible salida:

```text
Escribiendo texto: "Hola"
Escribiendo texto: " mundo"
Contenido actual: Hola mundo
Limpiando todo el texto.
Contenido después de limpiar: 

Deshaciendo última operación...
Restaurando contenido anterior del editor.
Contenido después de deshacer: Hola mundo
```

*(Los mensajes exactos pueden variar, pero la idea es que el comando de limpiar pueda deshacerse restaurando el contenido previo.)*

---

## Cómo funciona el deshacer simple

- Cada comando tiene la opción de implementar `undo()` (aquí se hace).
- `CommandInvoker` mantiene una **pila** (o lista) de comandos ejecutados.
- `undoLastCommand()` toma el último comando y llama a su método `undo()`.

En este ejemplo:

- `WriteTextCommand` guarda la longitud previa del texto, para poder recortarlo si se deshace.
- `ClearTextCommand` guarda el contenido anterior para restaurarlo.

---

## Cómo extender la funcionalidad

Para agregar un nuevo comando, por ejemplo **reemplazar texto**:

1. **Crear un nuevo comando concreto:**

   ```java
   public class ReplaceTextCommand implements Command {

       private TextEditor editor;
       private String newText;
       private String previousContent;

       public ReplaceTextCommand(TextEditor editor, String newText) {
           this.editor = editor;
           this.newText = newText;
       }

       @Override
       public void execute() {
           previousContent = editor.getContent();
           editor.clear();
           editor.write(newText);
       }

       @Override
       public void undo() {
           editor.clear();
           editor.write(previousContent);
       }
   }
   ```

2. **Usarlo en `Main`** como cualquier otro comando.

No es necesario cambiar:

- `TextEditor`
- `CommandInvoker`
- Otros comandos

Esto demuestra el principio **Open/Closed**.

---

## Lecciones clave

- El patrón Command encapsula una acción como un objeto:
  - Esto permite **desacoplar** al invocador del receptor.
  - Facilita deshacer/rehacer y el registro de acciones.
- Cada comando se encarga de:
  - Saber qué receptor tocar.
  - Cómo ejecutar la acción.
  - Opcionalmente, cómo deshacerla.
- El invocador solo sabe que puede ejecutar y, eventualmente, deshacer comandos.