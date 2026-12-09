// Q6. Generic Employee - T = Employee ID, U = Employee Name
public class Q06_GenericEmployee {

    static class Employee<T, U> {
        private T id;
        private U name;

        Employee(T id, U name) {
            this.id = id;
            this.name = name;
        }

        void display() {
            System.out.println("Employee ID: " + id + ", Name: " + name);
        }
    }

    public static void main(String[] args) {
        Employee<Integer, String> e1 = new Employee<>(201, "Amit");
        Employee<String, String> e2 = new Employee<>("E-202", "Neha");

        e1.display();
        e2.display();
    }
}
