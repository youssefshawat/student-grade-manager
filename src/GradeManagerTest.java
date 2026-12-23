/**
 * Tiny self-checks without any test framework.
 * Run with: java -cp out GradeManagerTest
 */
public class GradeManagerTest {
    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAILED: " + message);
        }
        System.out.println("OK: " + message);
    }

    public static void main(String[] args) {
        Student sara = new Student("S002", "Sara");
        sara.addGrade("Programming", 98);
        sara.addGrade("Math", 92);
        check(Math.abs(sara.average() - 95.0) < 0.001, "average calculation");
        check(sara.letterGrade().equals("A"), "letter grade A");
        check(sara.bestSubject().equals("Programming"), "best subject");

        GradeManager manager = new GradeManager();
        manager.addStudent(sara);
        Student omar = new Student("S003", "Omar");
        omar.addGrade("Programming", 70);
        manager.addStudent(omar);

        check(manager.topStudent().orElseThrow().getName().equals("Sara"), "top student");
        check(Math.abs(manager.subjectAverage("Programming") - 84.0) < 0.001, "subject average");
        check(manager.toCsv().contains("S002,Sara"), "csv export content");

        boolean duplicateRejected = false;
        try {
            manager.addStudent(new Student("S002", "Duplicate"));
        } catch (IllegalArgumentException expected) {
            duplicateRejected = true;
        }
        check(duplicateRejected, "duplicate id rejected");

        boolean badGradeRejected = false;
        try {
            omar.addGrade("Math", 150);
        } catch (IllegalArgumentException expected) {
            badGradeRejected = true;
        }
        check(badGradeRejected, "grade above 100 rejected");

        System.out.println("All checks passed.");
    }
}
