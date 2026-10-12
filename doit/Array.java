import java.util.Scanner;
class Array{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter size of an array");
        int a = s.nextInt();
        int[]n = new int[a];

        for(int i = 0;i<a;i++){
            n[i]=s.nextInt();
        }
        for(int i =0;i<a;i++){
            for(int j=i+1;j<a;j++){
                if(n[i]>n[j]){
                    int temp = n[i];
                    n[i]=n[j];
                    n[j]=temp;
                }
            }
        }
        System.out.println("printing in ascending:");
        for(int i=0;i<a;i++){
        System.out.println(n[i]);
        }
        
    }
}