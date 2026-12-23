import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A student with a set of subject grades (each grade is out of 100).
 */
public class Student {
    private final String id;
    private final String name;
    private final Map<String, Double> grades = new LinkedHashMap<>();

    public Student(String id, String name) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Student id must not be empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be empty");
        }
        this.id = id;
        this.name = name;
    }

    public void addGrade(String subject, double grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100: " + grade);
        }
        grades.put(subject, grade);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Map<String, Double> getGrades() {
        return Collections.unmodifiableMap(grades);
    }

    public double average() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (double grade : grades.values()) {
            sum += grade;
        }
        return sum / grades.size();
    }

    /** Simple GPA on a 4.0 scale, derived from the percentage average. */
    public double gpa() {
        return Math.min(4.0, average() / 25.0);
    }

    public String letterGrade() {
        double avg = average();
        if (avg >= 90) return "A";
        if (avg >= 80) return "B";
        if (avg >= 70) return "C";
        if (avg >= 60) return "D";
        return "F";
    }

    public String bestSubject() {
        String best = null;
        double bestGrade = -1;
        for (Map.Entry<String, Double> entry : grades.entrySet()) {
            if (entry.getValue() > bestGrade) {
                bestGrade = entry.getValue();
                best = entry.getKey();
            }
        }
        return best;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - average %.2f, GPA %.2f, grade %s",
                name, id, average(), gpa(), letterGrade());
    }
}
