import java.io.IOException;
import java.nio.file.Path;

/**
 * Demo entry point: builds a small class, prints a ranking report,
 * shows per-subject averages, and exports the results to students.csv.
 */
public class Main {
    public static void main(String[] args) throws IOException {
        GradeManager manager = new GradeManager();

        Student ahmed = new Student("S001", "Ahmed");
        ahmed.addGrade("Programming", 95);
        ahmed.addGrade("Statistics", 88);
        ahmed.addGrade("Math", 90);
        ahmed.addGrade("English", 82);

        Student sara = new Student("S002", "Sara");
        sara.addGrade("Programming", 98);
        sara.addGrade("Statistics", 94);
        sara.addGrade("Math", 92);
        sara.addGrade("English", 96);

        Student omar = new Student("S003", "Omar");
        omar.addGrade("Programming", 70);
        omar.addGrade("Statistics", 65);
        omar.addGrade("Math", 72);
        omar.addGrade("English", 68);

        Student nour = new Student("S004", "Nour");
        nour.addGrade("Programming", 85);
        nour.addGrade("Statistics", 90);
        nour.addGrade("Math", 84);
        nour.addGrade("English", 91);

        manager.addStudent(ahmed);
        manager.addStudent(sara);
        manager.addStudent(omar);
        manager.addStudent(nour);

        manager.printReport();

        System.out.println("\n=== Subject Averages ===");
        for (String subject : new String[] {"Programming", "Statistics", "Math", "English"}) {
            System.out.printf("%s: %.2f%n", subject, manager.subjectAverage(subject));
        }

        System.out.println("\nStudents with average >= 85: " + manager.studentsAbove(85).size());

        manager.exportCsv(Path.of("students.csv"));
        System.out.println("Exported ranking to students.csv");
    }
}
