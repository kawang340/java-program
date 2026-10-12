/*Write a program to print the area and perimeter of a triangle having sides of 3, 4 and 5 units by creating a class named
‘Trinagle’ with constructor having the three sides as its parameter.*/

// triangle having 3 sides
class Triangle{
    int a;
    int b;
    int c;
    int p;
    double s,ar;

    Triangle(int x,int y, int z){
        a=x;
        b=y;
        c=z;
    }
     void perimeter(){
         p =(a+b+c);

     }
     void area(){
         s = p/2;
         ar= Math.sqrt(s*(s-a)*(s-b)*(s-c));
        
     }
     void display(){
        System.out.println("perimeter is:"+p);
        System.out.println("area is:"+ar);
     }

}
class Triangledemo{
    public static void main(String[] args){
        Triangle t = new Triangle(5,5,5);
        t.perimeter();
        t.area();
        t.display();
    }
}