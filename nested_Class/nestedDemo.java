// same as before but with static inner class
class Outer{
    static int age=16; // static inner class can't access non static variable of  outer class
      static class Inner{
        void display(){
          System.out.println("age is:"+age);
        }
      }
}

 class nestedDemo{
    public static void main(String[] args){
        Outer.Inner i = new Outer.Inner();
        i.display();
    }
 }