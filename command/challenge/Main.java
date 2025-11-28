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