import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<Integer, Student> studentsMap = new HashMap<Integer, Student>();
        HashMap<String, Course> coursesMap = new HashMap<String, Course>();


        Student s1 = new Student("Giorgi", 1);
        Student s2 = new Student("Nino", 2);
        Student s3 = new Student("Levan", 3);


        Lecturer l1 = new Lecturer("Dato", 10);


        studentsMap.put(s1.id, s1);
        studentsMap.put(s2.id, s2);
        studentsMap.put(s3.id, s3);


        Course c1 = new Course("Java Basic", l1);
        coursesMap.put(c1.courseName, c1);



        c1.addStudent(s1);
        c1.addStudent(s3);


        System.out.println("Course Info");
        c1.displayInfo();



        System.out.println("\nStudent Info");
        s1.displayInfo();
        s3.displayInfo();


        System.out.println("\nLecturer Info");
        l1.displayInfo();


        System.out.println("\nFind Student");
        int searchId = 3;
        Student found = studentsMap.get(searchId);
        if (found != null) {
            System.out.println("Found student: " + found.name + ", Course count: " + found.countCourses());
        }
        System.out.println("\nRemove Course");
        s3.removeCourse("Java Basic");
        System.out.println("Levan's courses after remove: " + s3.countCourses());
    }
}