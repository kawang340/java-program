import java.util.Scanner;
class Great{
    public static void main(String[] args){
       Scanner s = new Scanner(System.in);
       int[]a = new int[3];
       System.out.println("enter three number:");
       for(int i = 0;i<a.length;i++){
          a[i]=s.nextInt();
       }
        int g = a[0];
        for(int i=0;i<a.length;i++){

           if(a[i]>g)
           g = a[i];
           }

       
       System.out.println("greatest is:"+g);
    }
}