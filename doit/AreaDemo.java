class Area{
    int a;
    int b;
    Area(int x, int y){
     a=x;
     b=y;
    }
     void display(){
        System.out.println("Area of rect is:"+(a*b));
        System.out.println("perimeter is:"+(2*(a+b)));
     }

}
class AreaDemo{
    public static void main(String[] args){
        Area a = new Area(5,3);
        a.display();
    }
}