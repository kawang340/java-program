class Rectangle{
    int length, breadth;
    Rectangle(int l, int b){
        length = l;
        breadth = b;
    }
    int area(){
        return length * breadth;
    }
    double perimeter(){
        return 2*(length+breadth);
    }


}
class RecDemo{
    public static void main(String[] args){
        Rectangle r = new Rectangle(4,5);
        int a  = r.area();
        double  p = r.perimeter();

         System.out.println("1st rectangle:"+a);
        System.out.println(+p);

        Rectangle r2 = new Rectangle(5,8);

         int a2 = r2.area();
        double  p2 = r2.perimeter();


        System.out.println("second rectangle:"+a2);
        System.out.println(+p2);
    }
}