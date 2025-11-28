public interface Command {
    void execute();
    void undo(); // para permitir deshacer (simple)
}