import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

// Q9. Modify a list while traversing using ListIterator (set and add)
public class Q09_ListIteratorModification {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C");
        list.add("Go");

        System.out.println("Original: " + list);

        ListIterator<String> it = list.listIterator();
        while (it.hasNext()) {
            String s = it.next();
            if (s.equals("C")) {
                it.set("C++");           // replace current element
            }
            if (s.equals("Python")) {
                it.add("JavaScript");    // insert after Python
            }
        }

        System.out.println("Modified: " + list);
    }
}
