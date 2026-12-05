
import java.util.*;

class QueueDemo24 {
    public static void main(String[] args) {

        Queue<String> q = new LinkedList<>();

        q.add("Ryan");
        q.add("Ram");
        q.add("Hari");

        System.out.println("Queue: " + q);

        q.remove();

        System.out.println("After removing: " + q);
        System.out.println("Front element: " + q.peek());
    }
}
