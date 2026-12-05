
import java.util.*;

class ListDemo22{
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();

        list.add("Ryan");
        list.add("Ram");
        list.add("Sita");

        System.out.println("List: " + list);

        list.remove("Ram");

        System.out.println("After removing: " + list);
        System.out.println("Size: " + list.size());
    }
}
