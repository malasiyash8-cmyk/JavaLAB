// Q3. Generic Student - T represents the student ID
public class Q03_GenericStudent {

    static class Student<T> {
        private T id;

        Student(T id) { this.id = id; }

        T getId() { return id; }
    }

    public static void main(String[] args) {
        Student<Integer> s = new Student<>(101);
        System.out.println("Student ID: " + s.getId());
    }
}
