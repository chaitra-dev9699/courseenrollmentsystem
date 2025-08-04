import java.util.ArrayList;
import java.util.List;

public class Student {
    private int studentId;
    private String studentName;
    private List<Course> enrolledCourses;

    public Student(int id, String name) {
        this.studentId = id;
        this.studentName = name;
        this.enrolledCourses = new ArrayList<>();
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void enroll(Course course) {
        enrolledCourses.add(course);
    }

    public void cancelEnrollment(Course course) {
        enrolledCourses.remove(course);
    }

    public void listCourses() {
        if (enrolledCourses.isEmpty()) {
            System.out.println("No courses enrolled.");
        } else {
            System.out.println("Enrolled courses:");
            for (Course c : enrolledCourses) {
                System.out.println(c);
            }
        }
    }
}
