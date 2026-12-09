import java.util.ArrayList;

// Q12. Generic Container<T> with add() and get()
public class Q12_GenericContainer {

    static class Container<T> {
        private ArrayList<T> items = new ArrayList<>();

        void add(T item) { items.add(item); }

        T get(int index) { return items.get(index); }

        int size() { return items.size(); }
    }

    public static void main(String[] args) {
        Container<Integer> ci = new Container<>();
        ci.add(10);
        ci.add(20);

        Container<String> cs = new Container<>();
        cs.add("Hello");
        cs.add("World");

        Container<Double> cd = new Container<>();
        cd.add(1.5);
        cd.add(2.5);

        System.out.println("Integer Container: " + ci.get(0) + ", " + ci.get(1));
        System.out.println("String Container : " + cs.get(0) + ", " + cs.get(1));
        System.out.println("Double Container : " + cd.get(0) + ", " + cd.get(1));
    }
}
