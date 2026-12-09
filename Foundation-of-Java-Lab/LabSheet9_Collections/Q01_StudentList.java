import java.util.ArrayList;

// Q1. ArrayList<String> of ten student names - display names and size
public class Q01_StudentList {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Amit");
        students.add("Neha");
        students.add("Rohit");
        students.add("Priya");
        students.add("Karan");
        students.add("Simran");
        students.add("Vikas");
        students.add("Anjali");
        students.add("Rahul");
        students.add("Pooja");

        System.out.println("Student Names:");
        for (String name : students) {
            System.out.println(name);
        }
        System.out.println("Total size: " + students.size());
    }
}
