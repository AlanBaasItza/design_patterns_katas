public class WriteTextCommand implements Command {

    private final TextEditor editor;
    private final String textToWrite;
    private int previousLength;

    public WriteTextCommand(TextEditor editor, String textToWrite) {
        this.editor = editor;
        this.textToWrite = textToWrite;
    }

    @Override
    public void execute() {
        // Guardamos la longitud previa para poder deshacer
        previousLength = editor.getContent().length();
        editor.write(textToWrite);
    }

    @Override
    public void undo() {
        String current = editor.getContent();
        if (current.length() >= previousLength) {
            String restored = current.substring(0, previousLength);
            System.out.println("Deshaciendo escritura. Restaurando contenido anterior.");
            editor.setContent(restored);
        }
    }
}