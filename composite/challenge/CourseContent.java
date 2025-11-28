import java.util.ArrayList;
import java.util.List;

public class CourseContent {

    private String title;
    private String type; // "COURSE", "MODULE", "RESOURCE"
    private int durationInMinutes;
    private List<CourseContent> children = new ArrayList<>();

    public CourseContent(String title, String type, int durationInMinutes) {
        this.title = title;
        this.type = type;
        this.durationInMinutes = durationInMinutes;
    }

    public void addChild(CourseContent child) {
        if ("RESOURCE".equals(this.type)) {
            System.out.println("No se pueden agregar hijos a un recurso: " + title);
            return;
        }
        children.add(child);
    }

    public int getTotalDuration() {
        if ("RESOURCE".equals(type)) {
            return durationInMinutes;
        }

        int total = 0;
        for (CourseContent child : children) {
            total += child.getTotalDuration();
        }
        return total;
    }

    public void print(String prefix) {
        System.out.println(prefix + type + ": " + title + " (" + durationInMinutes + " min)");

        for (CourseContent child : children) {
            child.print(prefix + "  ");
        }
    }
}