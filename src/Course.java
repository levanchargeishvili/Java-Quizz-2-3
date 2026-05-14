import java.util.ArrayList;

public class Course {

    String courseName;
    Lecturer lecturer;
    ArrayList<Student> students = new ArrayList<Student>();

    public Course(String cName, Lecturer l) {

        courseName = cName;
        lecturer = l;
    }

    public void addStudent(Student s) {

        students.add(s);
        s.addCourse(courseName);
    }

    public void displayInfo() {

        System.out.println("Course Name: " + courseName);
        System.out.println("Lecturer is: " + lecturer.name);
        System.out.println("Students in this course:");

        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i).name);
        }
    }
}