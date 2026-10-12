
import java.util.Scanner;
class Alpha{
   public static void main(String[] args){
     System.out.println("Enter character:");
     Scanner s = new Scanner(System.in);
     char c = s.next().charAt(0);

     if(Character.isLetter(c)){
        System.out.println("it is an alphabet");
     }else{
        System.out.println("it is not an alphabet");
     }
     

   }
}