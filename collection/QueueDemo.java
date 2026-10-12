import java.util.*;

class QueueDemo {
    public static void main(String[] args) {

        Queue<String> q = new LinkedList<>();

        q.add("Ram");
        q.add("Hari");
        q.add("Ryan");

        System.out.println("Queue:");

        System.out.println(q);

         q.remove();

        System.out.println("After removing:");
        System.out.println(q);
    }
}