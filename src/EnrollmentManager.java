import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EnrollmentManager {
    private List<Course> courseList = new ArrayList<>();
    private List<Student> studentList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void showMainMenu() {
        System.out.println("\n--- Course Enrollment System ---");
        System.out.println("1. Add Course");
        System.out.println("2. View Courses");
        System.out.println("3. Delete Course");
        System.out.println("4. Add Student");
        System.out.println("5. Enroll Student in Course");
        System.out.println("6. View Student Courses");
        System.out.println("7. Exit");
    }

    public void start() {
        int choice;
        do {
            showMainMenu();
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addCourse();
                case 2 -> viewCourses();
                case 3 -> deleteCourse();
                case 4 -> addStudent();
                case 5 -> enrollStudent();
                case 6 -> viewStudentCourses();
                case 7 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 7);
    }

    private void addCourse() {
        System.out.print("Enter Course ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // clear buffer
        System.out.print("Enter Course Name: ");
        String name = scanner.nextLine();
        courseList.add(new Course(id, name));
        System.out.println("Course added.");
    }

    private void viewCourses() {
        if (courseList.isEmpty()) {
            System.out.println("No courses available.");
        } else {
            System.out.println("Courses:");
            for (Course c : courseList) {
                System.out.println(c);
            }
        }
    }

    private void deleteCourse() {
        System.out.print("Enter Course ID to delete: ");
        int id = scanner.nextInt();
        courseList.removeIf(course -> course.getCourseId() == id);
        System.out.println("Course deleted if it existed.");
    }

    private void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // clear buffer
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        studentList.add(new Student(id, name));
        System.out.println("Student added.");
    }

    private void enrollStudent() {
        System.out.print("Enter Student ID: ");
        int sid = scanner.nextInt();
        System.out.print("Enter Course ID: ");
        int cid = scanner.nextInt();

        Student student = findStudentById(sid);
        Course course = findCourseById(cid);

        if (student != null && course != null) {
            student.enroll(course);
            System.out.println("Student enrolled in course.");
        } else {
            System.out.println("Student or course not found.");
        }
    }

    private void viewStudentCourses() {
        System.out.print("Enter Student ID: ");
        int sid = scanner.nextInt();
        Student student = findStudentById(sid);
        if (student != null) {
            student.listCourses();
        } else {
            System.out.println("Student not found.");
        }
    }

    private Student findStudentById(int id) {
        for (Student s : studentList) {
            if (s.getStudentId() == id) {
                return s;
            }
        }
        return null;
    }

    private Course findCourseById(int id) {
        for (Course c : courseList) {
            if (c.getCourseId() == id) {
                return c;
            }
        }
        return null;
    }
}