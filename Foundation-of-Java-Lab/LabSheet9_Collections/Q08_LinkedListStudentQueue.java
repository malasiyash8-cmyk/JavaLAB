import java.util.LinkedList;

// Q8. LinkedList as a student queue for a lab
public class Q08_LinkedListStudentQueue {
    public static void main(String[] args) {
        LinkedList<String> queue = new LinkedList<>();

        queue.addLast("Amit");
        queue.addLast("Neha");
        queue.addLast("Rohit");
        System.out.println("Queue                : " + queue);

        queue.addFirst("Priya");   // VIP student goes to front
        System.out.println("After addFirst(Priya): " + queue);

        queue.addLast("Karan");
        System.out.println("After addLast(Karan) : " + queue);

        System.out.println("removeFirst() -> " + queue.removeFirst());
        System.out.println("removeLast()  -> " + queue.removeLast());

        System.out.println("Final Queue          : " + queue);
    }
}
