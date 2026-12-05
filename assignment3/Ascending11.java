//ascending ordre of string
import java.util.*;
class Ascending11{
    public static void main(String[] args){
      Scanner s = new Scanner(System.in);
       System.out.println("how many strigs?:");
       
      int n = s.nextInt();
      s.nextLine();
      String[] str = new String[n];

      System.out.println("enter strings:");
      for(int i = 0;i<n;i++){
        str[i]=s.nextLine();
      }
      Arrays.sort(str);
      System.out.println("After sorting:");
      for(String st:str){
        System.out.println(st);
      }
    }
}