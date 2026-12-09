import java.util.ArrayList;

// Q3. Replace second name using set() and remove the fourth student
public class Q03_UpdateStudentName {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Amit");
        students.add("Neha");
        students.add("Rohit");
        students.add("Priya");
        students.add("Karan");

        System.out.println("Original : " + students);

        students.set(1, "Nisha");      // second student (index 1)
        System.out.println("After set: " + students);

        students.remove(3);            // fourth student (index 3)
        System.out.println("After remove: " + students);
    }
}
