public class ClearTextCommand implements Command {

    private final TextEditor editor;
    private String previousContent;

    public ClearTextCommand(TextEditor editor) {
        this.editor = editor;
    }

    @Override
    public void execute() {
        // Guardamos el contenido previo para poder deshacer
        previousContent = editor.getContent();
        editor.clear();
    }

    @Override
    public void undo() {
        System.out.println("Restaurando contenido anterior del editor.");
        editor.setContent(previousContent);
    }
}