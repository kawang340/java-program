class Add{// using  generic method to add two num 19 no
    <t extends Number> void display(t a, t b){
        double c = a.doubleValue() + b.doubleValue();
        System.out.println("Sum is:"+c);
    }
}
class AddDemo{
    public static void main(String[] args){
        Add a = new Add();
        a.display(3.4, 4.5);
    }
}