import java.util.ArrayList;
import java.util.List;

public class Module extends CourseComponent {

    private List<CourseComponent> children = new ArrayList<>();

    public Module(String title) {
        super(title, 0);
    }

    @Override
    public void add(CourseComponent component) {
        children.add(component);
    }

    @Override
    public void remove(CourseComponent component) {
        children.remove(component);
    }

    @Override
    public int getTotalDuration() {
        int total = 0;
        for (CourseComponent child : children) {
            total += child.getTotalDuration();
        }
        return total;
    }

    @Override
    public void print(String prefix) {
        System.out.println(prefix + "Módulo: " + getTitle() + " (" + getDurationInMinutes() + " min)");
        for (CourseComponent child : children) {
            child.print(prefix + "  ");
        }
    }
}