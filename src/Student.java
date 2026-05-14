import java.util.ArrayList;

public class Student extends Person {

    ArrayList<String> enrolledCourses = new ArrayList<String>();

    public Student(String n, int i) {
        super(n, i);
    }

    public void addCourse(String courseName) {

        boolean found = false;

        for (int i = 0; i < enrolledCourses.size(); i++) {

            if (enrolledCourses.get(i).equals(courseName)) {

                found = true;
            }
        }

        if (found == false) {

            enrolledCourses.add(courseName);
        }
    }


    public void removeCourse(String courseName) {

        for (int i = 0; i < enrolledCourses.size(); i++) {

            if (enrolledCourses.get(i).equals(courseName)) {

                enrolledCourses.remove(i);
                break;
            }
        }
    }


    public int countCourses() {
        int count = 0;
        for (int i = 0; i < enrolledCourses.size(); i++) {

            count++;

        }
        return count;
    }



    public void displayInfo() {

        System.out.println("Student: " + name + " ID: " + id);
        System.out.println("Courses: ");

        for (int i = 0; i < enrolledCourses.size(); i++) {
            System.out.println("- " + enrolledCourses.get(i));
        }
    }
}