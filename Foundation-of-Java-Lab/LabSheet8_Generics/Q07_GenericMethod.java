// Q7. Generic method display() for Integer, Double, String and Character
public class Q07_GenericMethod {

    static <T> void display(T value) {
        System.out.println("Value: " + value);
    }

    public static void main(String[] args) {
        display(10);
        display(3.14);
        display("Java");
        display('A');
    }
}
