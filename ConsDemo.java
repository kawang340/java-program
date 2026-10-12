class Cons{ 
    int length;
    int breadth;

   Cons(int l, int b){
        length = l;
        breadth = b; 
    }
    Cons(Cons c2){
        this.length = c2.length;
        this.breadth = c2.breadth;
    }
    Cons(){

    }
   public void calculate(){
    System.out.println("answer is:"+length*breadth);
   }
}

class ConsDemo{
    public static void main(String[] args){
        Cons c = new Cons(6,5);
        

        Cons c2 = new Cons(c);
        c2.calculate();
    }
}