import java.util.ArrayList;

// Q9. ArrayList<Integer> with 10 numbers displayed using a loop
public class Q09_GenericArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            list.add(i * 10);
        }

        System.out.println("Numbers in the list:");
        for (int n : list) {
            System.out.println(n);
        }
    }
}
