// Q2. Generic Result - stores marks as Integer or Double
public class Q02_GenericResult {

    static class Result<T> {
        private T marks;

        Result(T marks) { this.marks = marks; }

        void display() { System.out.println("Marks: " + marks); }
    }

    public static void main(String[] args) {
        Result<Integer> r1 = new Result<>(85);
        Result<Double> r2 = new Result<>(88.75);

        r1.display();
        r2.display();
    }
}
