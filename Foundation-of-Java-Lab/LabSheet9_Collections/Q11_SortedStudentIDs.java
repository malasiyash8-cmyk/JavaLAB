import java.util.TreeSet;

// Q11. TreeSet of student IDs: unique + sorted, first(), last(), higher(), lower()
public class Q11_SortedStudentIDs {
    public static void main(String[] args) {
        TreeSet<Integer> ids = new TreeSet<>();
        ids.add(105);
        ids.add(101);
        ids.add(103);
        ids.add(101);   // duplicate
        ids.add(107);
        ids.add(103);   // duplicate
        ids.add(102);

        System.out.println("Unique sorted IDs: " + ids);
        System.out.println("first()      : " + ids.first());
        System.out.println("last()       : " + ids.last());
        System.out.println("higher(103)  : " + ids.higher(103));  // strictly greater
        System.out.println("lower(103)   : " + ids.lower(103));   // strictly smaller
    }
}
