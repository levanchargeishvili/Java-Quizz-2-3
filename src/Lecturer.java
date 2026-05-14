import java.util.ArrayList;

public class Lecturer extends Person {
    ArrayList<String> teachingCourses = new ArrayList<String>();

    public Lecturer(String n, int i) {
        super(n, i);
    }

    public void addCourse(String courseName) {
        teachingCourses.add(courseName);
    }

    public void displayInfo() {
        System.out.println("Lecturer: " + name + " ID: " + id);
        System.out.println("Teaches: " + teachingCourses);
    }
}