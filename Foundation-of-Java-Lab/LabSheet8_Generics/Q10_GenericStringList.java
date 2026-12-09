import java.util.ArrayList;

// Q10. ArrayList<String> with add(), get(), set(), remove(), size()
public class Q10_GenericStringList {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Amit");
        names.add("Neha");
        names.add("Rohit");
        names.add("Priya");
        names.add("Karan");

        System.out.println("Initial list : " + names);
        System.out.println("Size         : " + names.size());

        names.add("Simran");
        System.out.println("After add()  : " + names);

        System.out.println("get(2)       : " + names.get(2));

        names.set(1, "Nisha");
        System.out.println("After set()  : " + names);

        names.remove(3);   // removes "Priya" (index 3)
        System.out.println("After remove : " + names);

        System.out.println("Final size   : " + names.size());
    }
}
