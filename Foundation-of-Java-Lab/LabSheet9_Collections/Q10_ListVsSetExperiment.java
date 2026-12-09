import java.util.ArrayList;
import java.util.HashSet;

// Q10. ArrayList vs HashSet with the same input
public class Q10_ListVsSetExperiment {
    public static void main(String[] args) {
        int[] input = {50, 20, 30, 20, 10, 50, 40, 10};

        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for (int n : input) {
            list.add(n);
            set.add(n);
        }

        System.out.println("Input   : 50 20 30 20 10 50 40 10");
        System.out.println("ArrayList: " + list);
        System.out.println("HashSet  : " + set);

        System.out.println("\nExplanation:");
        System.out.println("1. Duplicates: ArrayList allows duplicates (size " + list.size()
                + "), HashSet stores only unique values (size " + set.size() + ").");
        System.out.println("2. Ordering  : ArrayList keeps insertion order; HashSet does not "
                + "guarantee any order (it depends on hash codes).");
    }
}
