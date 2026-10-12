import java.util.Scanner;
class Check{
    public static void main(String[] args){
        Scanner s  = new Scanner(System.in);
        System.out.println("Enter number:");
        int n = s.nextInt();

        if(n%2==0){
            System.out.println("it is even");
        }else{
            System.out.println("it is not even:");
        }
    }
}