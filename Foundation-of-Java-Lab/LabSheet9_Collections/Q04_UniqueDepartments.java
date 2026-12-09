import java.util.HashSet;

// Q4. HashSet removes duplicate department names
public class Q04_UniqueDepartments {
    public static void main(String[] args) {
        HashSet<String> departments = new HashSet<>();
        departments.add("CSE");
        departments.add("ECE");
        departments.add("CSE");      // duplicate - ignored
        departments.add("ME");
        departments.add("ECE");      // duplicate - ignored
        departments.add("Civil");

        System.out.println("Unique Departments:");
        for (String d : departments) {
            System.out.println(d);
        }
        System.out.println("Total unique: " + departments.size());
    }
}
