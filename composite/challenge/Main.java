public class Main {
    public static void main(String[] args) {
        CourseContent course = new CourseContent("Curso de Patrones de Diseño", "COURSE", 0);

        CourseContent module1 = new CourseContent("Introducción", "MODULE", 0);
        CourseContent module2 = new CourseContent("Patrones Estructurales", "MODULE", 0);

        CourseContent resource1 = new CourseContent("Video: ¿Qué son los patrones?", "RESOURCE", 10);
        CourseContent resource2 = new CourseContent("PDF: Resumen de patrones", "RESOURCE", 5);
        CourseContent resource3 = new CourseContent("Video: Composite", "RESOURCE", 15);

        module1.addChild(resource1);
        module1.addChild(resource2);

        module2.addChild(resource3);

        course.addChild(module1);
        course.addChild(module2);

        System.out.println("Contenido del curso:");
        course.print("");

        System.out.println("\nDuración total del curso: " +
                course.getTotalDuration() + " minutos");
    }
}