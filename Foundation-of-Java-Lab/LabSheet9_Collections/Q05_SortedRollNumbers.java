import java.util.TreeSet;

// Q5. TreeSet keeps elements in sorted order
public class Q05_SortedRollNumbers {
    public static void main(String[] args) {
        TreeSet<Integer> rolls = new TreeSet<>();
        int[] input = {45, 12, 78, 23, 5, 91, 34, 67, 2, 56};

        for (int r : input) {
            rolls.add(r);
        }

        System.out.println("Sorted Roll Numbers:");
        for (int r : rolls) {
            System.out.print(r + " ");
        }
        System.out.println();
    }
}
