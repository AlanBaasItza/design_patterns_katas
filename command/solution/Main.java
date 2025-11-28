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

        System.out.println("\nDeshaciendo última operación...");
        invoker.undoLastCommand();
        System.out.println("Contenido después de deshacer: " + editor.getContent());
    }
}