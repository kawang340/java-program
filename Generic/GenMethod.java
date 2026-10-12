// here i am trying to create generic methond 
class Box{
    
    <T>void display(T value){
        System.out.println("value is:" +value);
    }
}
 class GenMethod{
    public static void main(String[] args){
        Box b = new Box();
        b.display(49);
    }
 }