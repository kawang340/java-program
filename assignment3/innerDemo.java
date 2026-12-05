// this is the example of inner class because it doesn't have static
class Super{
    int age;
    class Sub{
        void display(){
            System.out.println("Age is:"+age);
    }
   }
}

 class innerDemo{
    public static void main(String[] args){
        Super s = new Super();
        s.age = 18;
        Super.Sub sub = s.new Sub();
        sub.display();
        
    }
 }