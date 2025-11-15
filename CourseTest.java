package day11homework;

public class CourseTest {
    public static void main(String[] args) {

        Course c1 = new Course("Java Programming", 8, 120);
        Course c2 = new Course("Web Development", 10, 150);

        c1.display();
        c2.display();

        Course.Platform.showPlatform();

        System.out.println("\nTotal Students Enrolled Across All Courses: " + Course.totalStudents);
    }
}
