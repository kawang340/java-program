
import java.util.*;
class All{
    public static void main(String[] args){
        System.out.println("enter n:");
        Scanner s = new Scanner(System.in);
         int n  = s.nextInt();
        System.out.println("Enter Strings:");
         String [] sa = new String[n];
         s.nextLine();// important

         for(int i = 0;i<sa.length;i++){
            sa[i] = s.nextLine();
         }

         for(int i = 0;i<sa.length;i++){
            System.out.println(sa[i].charAt(0));
         }


         
         // for(int i = 0;i<sa.length;i++){
         //     if(sa[i].compareTo(sa[i+1])>0){
         //       String temp = sa[i];
         //       sa[i] = sa[i+1];
         //       sa[i+1]=temp;
         //     }
         // }

         for(int i = 0;i<sa.length;i++){
            for(int j = i+1;j<sa.length;j++){
               if(sa[i].charAt(0) > sa[j].charAt(0)){
                  String temp = sa[i];
                  sa[i] = sa[j];
                  sa[j]= temp;
               }
            }
         }
         System.out.println(sa[1]);
         



    }
}