import java.util.*;

class DequeDemo {
    public static void main(String[] args) {

        Deque<String> d = new ArrayDeque<>();

        d.addFirst("Ram");
        d.addLast("Hari");
        d.addLast("Ryan");

        System.out.println("Deque:");
        System.out.println(d);

        d.removeFirst();

        System.out.println("After removing first:");
        System.out.println(d);

        d.removeLast();

        System.out.println("After removing last:");
        System.out.println(d);
    }
}