import java.util.ArrayList;
import java.util.Scanner;

// Q11. Search a number in ArrayList<Integer> using contains()
public class Q11_SearchInGenericList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            list.add(i * 5);
        }
        System.out.println("List: " + list);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to search: ");
        int num = sc.nextInt();

        if (list.contains(num)) {
            System.out.println(num + " exists in the list.");
        } else {
            System.out.println(num + " does NOT exist in the list.");
        }
        sc.close();
    }
}
