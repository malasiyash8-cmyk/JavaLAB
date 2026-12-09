import java.util.ArrayList;
import java.util.ListIterator;

// Q13. ListIterator forward/backward with nextIndex() and previousIndex()
public class Q13_ListIteratorReport {
    public static void main(String[] args) {
        ArrayList<String> courses = new ArrayList<>();
        courses.add("Java");
        courses.add("DBMS");
        courses.add("Networks");
        courses.add("OS");
        courses.add("Python");

        ListIterator<String> it = courses.listIterator();

        System.out.println("--- Forward ---");
        while (it.hasNext()) {
            int next = it.nextIndex();
            String c = it.next();
            System.out.println("nextIndex was " + next + " -> " + c);
        }

        System.out.println("\n--- Backward ---");
        while (it.hasPrevious()) {
            int prev = it.previousIndex();
            String c = it.previous();
            System.out.println("previousIndex was " + prev + " -> " + c);
        }
    }
}
