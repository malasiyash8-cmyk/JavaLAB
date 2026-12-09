// Q8. Generic method that accepts three values of the same type
public class Q08_GenericMethodThreeValues {

    static <T> void display(T a, T b, T c) {
        System.out.println(a + " | " + b + " | " + c);
    }

    public static void main(String[] args) {
        display(1, 2, 3);
        display("Java", "Python", "C++");
        display(1.1, 2.2, 3.3);
    }
}
