interface Animal{
    void walk();

}
interface Herbivore{

}
   class Horse implements Animal,Herbivore{
    public void walk(){
        System.out.println("walks on 6 legs");
    }
   }

   class InterfaceDemo{
    public static void main(String[] args){
      Horse h= new Horse();
      h.walk();
    }
   }