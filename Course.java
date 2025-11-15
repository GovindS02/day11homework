package day11homework;
public class Course {

    final String creatorName = "CodeMentor Academy";
    static int totalStudents = 0;

    String courseName;
    int durationWeeks;
    int students;

    Course(String courseName, int durationWeeks, int students) {
        this.courseName = courseName;
        this.durationWeeks = durationWeeks;
        this.students = students;
        totalStudents += students;
    }

    static class Platform {
        static void showPlatform() {
            System.out.println("Courses are hosted on CodeMentor");
        }
    }

    void display() {
        System.out.println("Course Name      : " + courseName);
        System.out.println("Duration (weeks) : " + durationWeeks);
        System.out.println("Students Enrolled: " + students);
        System.out.println("Creator          : " + creatorName);
        System.out.println("----------------------------------");
    }
}
