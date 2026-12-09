import java.util.ArrayList;
import java.util.Scanner;

// Q6. Search a course in ArrayList<String> using contains()
public class Q06_ArrayListSearching {
    public static void main(String[] args) {
        ArrayList<String> courses = new ArrayList<>();
        courses.add("Java");
        courses.add("Python");
        courses.add("DBMS");
        courses.add("Operating Systems");
        courses.add("Computer Networks");

        System.out.println("Courses: " + courses);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter course name to search: ");
        String course = sc.nextLine();

        if (courses.contains(course)) {
            System.out.println("Course '" + course + "' exists.");
        } else {
            System.out.println("Course '" + course + "' does not exist.");
        }
        sc.close();
    }
}
