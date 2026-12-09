import java.util.ArrayList;
import java.util.Scanner;

// Q15. Mini Generic Student Management Program
public class Q15_MiniGenericStudentManagement {

    // Generic class with multiple type parameters
    static class Student<T, U, V> {
        private T id;
        private U name;
        private V marks;

        // Constructor
        Student(T id, U name, V marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        T getId() { return id; }
        U getName() { return name; }
        V getMarks() { return marks; }

        @Override
        public String toString() {
            return "ID: " + id + " | Name: " + name + " | Marks: " + marks;
        }
    }

    // Display all students using a loop
    static void displayAll(ArrayList<Student<Integer, String, Double>> list) {
        System.out.println("\n--- All Students ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }

    // Search by ID (loop based)
    static void searchById(ArrayList<Student<Integer, String, Double>> list, int id) {
        for (Student<Integer, String, Double> s : list) {
            if (s.getId() == id) {
                System.out.println("Found -> " + s);
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found.");
    }

    public static void main(String[] args) {
        ArrayList<Student<Integer, String, Double>> students = new ArrayList<>();

        students.add(new Student<>(1, "Amit", 82.5));
        students.add(new Student<>(2, "Neha", 91.0));
        students.add(new Student<>(3, "Rohit", 74.25));
        students.add(new Student<>(4, "Priya", 88.0));
        students.add(new Student<>(5, "Karan", 69.5));

        displayAll(students);

        System.out.println("\nTotal number of students: " + students.size());

        // contains() demonstration (uses equals(); same object reference -> true)
        Student<Integer, String, Double> first = students.get(0);
        System.out.println("List contains first student object? " + students.contains(first));

        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter Student ID to search: ");
        int id = sc.nextInt();
        searchById(students, id);
        sc.close();

        // Type safety demonstration
        System.out.println("\n--- Type Safety ---");
        System.out.println("The list only accepts Student<Integer, String, Double>.");
        System.out.println("Example (will NOT compile if uncommented):");
        System.out.println("  students.add(new Student<>(\"six\", 6, \"high\")); // compile-time error");
        // students.add(new Student<>("six", 6, "high")); // <-- compile error: wrong types
    }
}
