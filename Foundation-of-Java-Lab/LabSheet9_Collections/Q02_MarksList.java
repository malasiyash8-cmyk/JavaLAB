import java.util.ArrayList;

// Q2. First, last and middle elements using get()
public class Q02_MarksList {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(78);
        marks.add(85);
        marks.add(92);
        marks.add(66);
        marks.add(74);

        System.out.println("Marks   : " + marks);
        System.out.println("First   : " + marks.get(0));
        System.out.println("Middle  : " + marks.get(marks.size() / 2));
        System.out.println("Last    : " + marks.get(marks.size() - 1));
    }
}
