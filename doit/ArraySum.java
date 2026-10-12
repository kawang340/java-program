import java.util.Scanner;
class ArraySum{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int [] n = new int[5];

        for(int i= 0;i<5;i++){
            n[i] = s.nextInt();
        }
           int sum = 0;
        for(int i = 0;i<5;i++){
            sum = sum+n[i];
        }
        System.out.println("Sum of element is:"+sum);
        }
 }
