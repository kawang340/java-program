import java.util.Scanner;
class palidrome{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int temp = n;
        int rev = 0;
        while(n>0){
            int r = n%10;
            rev = rev*10+r;
            n = n/10;
        }
        if(temp==rev){
          System.out.println("It is palindrome");
        }else{
            System.out.println("It is not palidrome");
        }
    }
}