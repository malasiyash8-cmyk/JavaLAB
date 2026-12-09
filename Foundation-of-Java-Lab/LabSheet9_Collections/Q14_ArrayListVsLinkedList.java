import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

// Q14. ArrayList vs LinkedList - same operations, timed, with comparison table
public class Q14_ArrayListVsLinkedList {

    static void run(String label, List<Integer> list) {
        int n = 50000;

        long t1 = System.nanoTime();
        for (int i = 0; i < n; i++) list.add(i);              // insertion at end
        long insertEnd = System.nanoTime() - t1;

        t1 = System.nanoTime();
        for (int i = 0; i < 1000; i++) list.add(0, i);        // insertion at start
        long insertStart = System.nanoTime() - t1;

        t1 = System.nanoTime();
        for (int i = 0; i < 1000; i++) list.get(list.size() / 2);   // get() from middle
        long getTime = System.nanoTime() - t1;

        t1 = System.nanoTime();
        long sum = 0;
        for (int x : list) sum += x;                          // iteration
        long iterTime = System.nanoTime() - t1;

        t1 = System.nanoTime();
        for (int i = 0; i < 1000; i++) list.remove(0);        // deletion from start
        long delTime = System.nanoTime() - t1;

        System.out.printf("%-11s| %12d | %12d | %12d | %12d | %12d | %d%n",
                label, insertEnd, insertStart, getTime, iterTime, delTime, list.size());
    }

    public static void main(String[] args) {
        System.out.println("Times in nanoseconds (will vary on each run)");
        System.out.printf("%-11s| %12s | %12s | %12s | %12s | %12s | %s%n",
                "Type", "Insert End", "Insert Start", "get(mid)", "Iteration", "Delete Start", "size()");
        System.out.println("-".repeat(100));

        run("ArrayList", new ArrayList<>());
        run("LinkedList", new LinkedList<>());

        System.out.println("\n===== Observation / Comparison Table =====");
        System.out.println("Operation        | ArrayList                  | LinkedList");
        System.out.println("-----------------|----------------------------|---------------------------");
        System.out.println("Insert at end    | Fast (amortized O(1))      | Fast (O(1))");
        System.out.println("Insert at start  | Slow (O(n), shifts items)  | Fast (O(1))");
        System.out.println("get(index)       | Very fast (O(1))           | Slow (O(n), traverses)");
        System.out.println("Delete at start  | Slow (O(n), shifts items)  | Fast (O(1))");
        System.out.println("size()           | O(1)                       | O(1)");
        System.out.println("Iteration        | Fast (contiguous memory)   | Slightly slower (pointers)");
        System.out.println("Memory           | Less                       | More (node + 2 references)");
    }
}
