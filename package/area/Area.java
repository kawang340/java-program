package area;

public class Area {

    public void rectangle(int l, int b) {
        int a = l * b;
        System.out.println("Area of rectangle: " + a);
    }

    public void circle(double r) {
        double a = 3.14 * r * r;
        System.out.println("Area of circle: " + a);
    }

    public void square(int s) {
        int a = s * s;
        System.out.println("Area of square: " + a);
    }
}