// here i am trying to understand about array list
import java.util.*;
class ListDemo{
    public static void main(String[] args){

        List<Integer> list = new ArrayList<>();// now we can only store integer type
        list.add(10);
        list.add(50);

        System.out.println(list);
        list.set(1,60);
        System.out.println(list);
        list.add(40);
        System.out.println(list);
        System.out.println(list.get(2));

        list.remove(1);// removes 
        System.out.println(list);

        System.out.println(list.size());// return size 
        
    
    }
}