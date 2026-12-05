// trying to create generic class 
class Generic<t>{
    t value;
    Generic(t value){
        this.value = value;
    }
   void display(){
    System.out.println("value is:"+value);
   }

}

 class Genclass19{
    public static void main(String[] args){

        Generic<Integer> g = new Generic<Integer>(40);
        g.display();
        Generic<String> s = new Generic<>("hello");
        s.display();
    }
 }