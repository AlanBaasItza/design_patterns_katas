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

    public void setContent(String newContent) {
        content.setLength(0);
        content.append(newContent);
    }
}