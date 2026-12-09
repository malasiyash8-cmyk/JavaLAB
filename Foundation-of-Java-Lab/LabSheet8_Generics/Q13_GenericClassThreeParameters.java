// Q13. Student<T, U, V> where T = ID, U = Name, V = Marks
public class Q13_GenericClassThreeParameters {

    static class Student<T, U, V> {
        private T id;
        private U name;
        private V marks;

        Student(T id, U name, V marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        void display() {
            System.out.println("ID: " + id + " | Name: " + name + " | Marks: " + marks);
        }
    }

    public static void main(String[] args) {
        Student<Integer, String, Double> s1 = new Student<>(1, "Amit", 85.5);
        Student<Integer, String, Integer> s2 = new Student<>(2, "Neha", 90);
        Student<String, String, Double> s3 = new Student<>("S-103", "Rohit", 78.25);

        s1.display();
        s2.display();
        s3.display();
    }
}
