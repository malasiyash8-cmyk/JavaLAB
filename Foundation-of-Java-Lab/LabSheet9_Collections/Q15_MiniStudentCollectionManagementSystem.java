import java.util.ArrayList;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Scanner;
import java.util.TreeSet;

// Q15 (printed as "Q315" in the sheet). Mini Student Collection Management System
// ArrayList  -> student records in insertion order
// HashSet    -> unique student IDs (no order)
// TreeSet    -> sorted student IDs
public class Q15_MiniStudentCollectionManagementSystem {

    static ArrayList<String> records = new ArrayList<>();   // "ID - Name"
    static HashSet<Integer> uniqueIds = new HashSet<>();
    static TreeSet<Integer> sortedIds = new TreeSet<>();

    static void addStudent(Scanner sc) {
        System.out.print("Enter Student ID  : ");
        int id = sc.nextInt();
        sc.nextLine();
        if (!uniqueIds.add(id)) {          // add() returns false for duplicates
            System.out.println("Duplicate ID! Student not added.");
            return;
        }
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        records.add(id + " - " + name);
        sortedIds.add(id);
        System.out.println("Student added.");
    }

    static void removeStudent(Scanner sc) {
        System.out.print("Enter Student ID to remove: ");
        int id = sc.nextInt();
        if (!uniqueIds.contains(id)) {
            System.out.println("Student ID not found.");
            return;
        }
        ListIterator<String> it = records.listIterator();
        while (it.hasNext()) {
            if (it.next().startsWith(id + " - ")) {
                it.remove();
                break;
            }
        }
        uniqueIds.remove(id);
        sortedIds.remove(id);
        System.out.println("Student removed.");
    }

    static void searchStudent(Scanner sc) {
        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();
        if (uniqueIds.contains(id)) {
            for (String r : records) {
                if (r.startsWith(id + " - ")) {
                    System.out.println("Found: " + r);
                }
            }
        } else {
            System.out.println("Student not found.");
        }
    }

    static void displayAll() {
        System.out.println("\nList (insertion order) : " + records);
        System.out.println("HashSet (unique IDs)   : " + uniqueIds);
        System.out.println("TreeSet (sorted IDs)   : " + sortedIds);
    }

    static void iterate() {
        ListIterator<String> it = records.listIterator();
        System.out.println("--- Forward ---");
        while (it.hasNext()) System.out.println(it.next());
        System.out.println("--- Backward ---");
        while (it.hasPrevious()) System.out.println(it.previous());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== Student Collection Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display Students");
            System.out.println("5. Count Students");
            System.out.println("6. Iterate (Forward/Backward)");
            System.out.println("7. Show List vs Set vs SortedSet difference");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent(sc);
                case 2 -> removeStudent(sc);
                case 3 -> searchStudent(sc);
                case 4 -> displayAll();
                case 5 -> System.out.println("Total students: " + records.size());
                case 6 -> iterate();
                case 7 -> {
                    System.out.println("List      : keeps insertion order, allows duplicates.");
                    System.out.println("Set       : (HashSet) unique elements, no guaranteed order.");
                    System.out.println("SortedSet : (TreeSet) unique elements, always sorted.");
                    displayAll();
                }
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        sc.close();
    }
}
