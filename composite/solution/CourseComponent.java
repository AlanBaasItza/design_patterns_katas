public abstract class CourseComponent {

    private String title;
    private int durationInMinutes;

    protected CourseComponent(String title, int durationInMinutes) {
        this.title = title;
        this.durationInMinutes = durationInMinutes;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    // Operaciones de composición: por defecto pueden no hacer nada o lanzar excepción
    public void add(CourseComponent component) {
        throw new UnsupportedOperationException("Operación no soportada");
    }

    public void remove(CourseComponent component) {
        throw new UnsupportedOperationException("Operación no soportada");
    }

    public int getTotalDuration() {
        // Por defecto, la duración total es la duración directa
        return durationInMinutes;
    }

    public abstract void print(String prefix);
}