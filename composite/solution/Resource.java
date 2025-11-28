public class Resource extends CourseComponent {

    public Resource(String title, int durationInMinutes) {
        super(title, durationInMinutes);
    }

    @Override
    public void print(String prefix) {
        System.out.println(prefix + "Recurso: " + getTitle() +
                " (" + getDurationInMinutes() + " min)");
    }
}