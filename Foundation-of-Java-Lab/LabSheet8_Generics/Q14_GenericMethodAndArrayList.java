import java.util.ArrayList;

// Q14. Generic method that displays all elements of an ArrayList<T>
public class Q14_GenericMethodAndArrayList {

    static <T> void displayList(ArrayList<T> list) {
        for (T item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ArrayList<Integer> intList = new ArrayList<>();
        intList.add(1);
        intList.add(2);
        intList.add(3);

        ArrayList<String> strList = new ArrayList<>();
        strList.add("Java");
        strList.add("Generics");
        strList.add("Rocks");

        System.out.print("Integer list: ");
        displayList(intList);
        System.out.print("String list : ");
        displayList(strList);
    }
}
