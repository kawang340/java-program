class BoxDemo{
    public static void main(String[] args){
   Box <Integer> b = new Box<>(30);
   b.display();
    }
   
   class Box<T>{
    T value;
    Box(T value){
        this.value = value;
    }
    void display(){
        System.out.println(value);
    }

   }
}