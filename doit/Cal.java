import java.util.Scanner;
class Cal{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        System.out.println("Enter two numbers:");
       int a = s.nextInt();
       int b = s.nextInt();

       System.out.println("sum is:"+(a+b));
       System.out.println("product is:"+(a*b));
    }
}