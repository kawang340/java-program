import java.util.*;// comparing two character
class Hello{
    public static void main(String[] args){

        Scanner s = new Scanner(System.in);
        System.out.println("Enter character:");

        char ch1 = s.next().charAt(0);
        char ch2= s.next().charAt(0);

        if(ch1>ch2){
           char temp = ch1;
           ch1 = ch2;
           ch2 = temp;
        }
         System.out.println(ch1+""+ch2);

    }
}