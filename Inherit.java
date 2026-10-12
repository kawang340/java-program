

class Shape{
    public void area(){
        System.out.println("displays area");
    }
}

class Triangle extends Shape{

    int l = 5;
    int h = 10;
    public void area(){
        System.out.println(1.0/2*l*h);
    }
}

public class Inherit{
    public static void main(String[] args){
     
     Triangle t = new Triangle();
     t.area();


    }
}