abstract class Animal{
   abstract public void walk();

   }

   class Horse extends Animal{
    public void walk(){
        System.out.println("walk on 4 legs");
    }
   }

class Cat extends Animal{
    public void walk(){
        System.out.println("walks on 3 legs");
    }
}
public class Abstra{
    public static void main(String[] args){
        Horse h = new Horse();
        h.walk();
    }
}