import java.util.Scanner;
class Prime{
    public static void main(String[] args){

        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
         int r=0;
        for(int i = 1;i<=n;i++){
            if(n%i==0){
                r++;
            }
        }
        if(r==2){
            System.out.println("it is prime:");
        }else{
            System.out.println("it is not prime:");
        }
    }
}