
import java.util.*;

class DequeDemo25 {
    public static void main(String[] args) {

        Deque<String> dq = new ArrayDeque<>();

        dq.addFirst("Ram");
        dq.addLast("Hari");
        dq.addLast("shyam");

        System.out.println("Deque: " + dq);

        dq.removeFirst();
        dq.removeLast();

        System.out.println("After removing: " + dq);
    }
}
