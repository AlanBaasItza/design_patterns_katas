public class Main {
    public static void main(String[] args) {
        CourseComponent course = new Course("Curso de Patrones de Diseño");

        CourseComponent module1 = new Module("Introducción");
        CourseComponent module2 = new Module("Patrones Estructurales");

        CourseComponent resource1 = new Resource("Video: ¿Qué son los patrones?", 10);
        CourseComponent resource2 = new Resource("PDF: Resumen de patrones", 5);
        CourseComponent resource3 = new Resource("Video: Composite", 15);

        module1.add(resource1);
        module1.add(resource2);

        module2.add(resource3);

        course.add(module1);
        course.add(module2);

        System.out.println("Contenido del curso:");
        course.print("");

        System.out.println("\nDuración total del curso: " +
                course.getTotalDuration() + " minutos");
    }
}