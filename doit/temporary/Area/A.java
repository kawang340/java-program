package Area;

public class A{
    public int a;
    public int b;
    
    public void rectangle(int l,int x){
        a=l;
        b=x;
        int c = a*b;
        System.out.println("area of rect is:"+c);
    }
    public void circle(double r){
        double a=r;
         double c = 3.14*a*a;
         System.out.println("Area of circle is:"+c);
    }
    public void square(int a){
        this.a = a;
        int c = a*a;
        System.out.println("Area of square is:"+c);
    }
}