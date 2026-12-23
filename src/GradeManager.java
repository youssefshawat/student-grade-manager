import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Holds a group of students and answers questions about them:
 * class average, ranking, top student, per-subject averages, CSV export.
 */
public class GradeManager {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (findById(student.getId()).isPresent()) {
            throw new IllegalArgumentException("Duplicate student id: " + student.getId());
        }
        students.add(student);
    }

    public Optional<Student> findById(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }

    public boolean removeStudent(String id) {
        return students.removeIf(student -> student.getId().equals(id));
    }

    public List<Student> getStudents() {
        return List.copyOf(students);
    }

    public double classAverage() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Student student : students) {
            sum += student.average();
        }
        return sum / students.size();
    }

    /** Students sorted from highest to lowest average. */
    public List<Student> ranking() {
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparingDouble(Student::average).reversed());
        return sorted;
    }

    public Optional<Student> topStudent() {
        List<Student> ranked = ranking();
        return ranked.isEmpty() ? Optional.empty() : Optional.of(ranked.get(0));
    }

    public List<Student> studentsAbove(double threshold) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.average() >= threshold) {
                result.add(student);
            }
        }
        return result;
    }

    /** Average grade of all students who took a given subject. */
    public double subjectAverage(String subject) {
        double sum = 0.0;
        int count = 0;
        for (Student student : students) {
            Double grade = student.getGrades().get(subject);
            if (grade != null) {
                sum += grade;
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public String toCsv() {
        StringBuilder csv = new StringBuilder("id,name,average,gpa,letter_grade,best_subject\n");
        for (Student student : ranking()) {
            csv.append(String.format("%s,%s,%.2f,%.2f,%s,%s%n",
                    student.getId(), student.getName(), student.average(),
                    student.gpa(), student.letterGrade(), student.bestSubject()));
        }
        return csv.toString();
    }

    public void exportCsv(Path path) throws IOException {
        Files.writeString(path, toCsv());
    }

    public void printReport() {
        System.out.println("=== Student Ranking ===");
        int rank = 1;
        for (Student student : ranking()) {
            System.out.printf("%d. %s%n", rank++, student);
        }
        System.out.printf("%nClass average: %.2f%n", classAverage());
        topStudent().ifPresent(top ->
                System.out.println("Top student: " + top.getName() + " (best subject: " + top.bestSubject() + ")"));
    }
}
