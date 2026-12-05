
import java.util.*;

class MapDemo23 {
    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Ryan");
        map.put(2, "Ram");
        map.put(3, "Hari");

        System.out.println("Map: " + map);

        map.remove(2);

        System.out.println("After removing: " + map);
        System.out.println("Value of key 1: " + map.get(1));
    }
}
