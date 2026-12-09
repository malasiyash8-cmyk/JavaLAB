import java.util.ArrayList;
import java.util.Collections;

// Q7. Collections.sort(), reverse(), max(), min(), frequency()
public class Q07_CollectionsUtilityMethods {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(40);
        list.add(10);
        list.add(30);
        list.add(10);
        list.add(50);
        list.add(20);

        System.out.println("Original  : " + list);

        Collections.sort(list);
        System.out.println("sort()    : " + list);

        Collections.reverse(list);
        System.out.println("reverse() : " + list);

        System.out.println("max()     : " + Collections.max(list));
        System.out.println("min()     : " + Collections.min(list));
        System.out.println("frequency of 10 : " + Collections.frequency(list, 10));
    }
}
