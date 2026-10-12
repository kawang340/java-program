//ascending ordre of string
import java.util.*;
class Ascending{
    public static void main(String[] args){
      Scanner s = new Scanner(System.in);

      int n = s.nextInt();
      s.nextLine();
      String[] str = new String[n];

      for(int i = 0;i<n;i++){
        System.out.println("enter string:");
        str[i]=s.nextLine();
      }
      Arrays.sort(str);
      for(String st:str){
        System.out.println(st);
      }
    }
}