   // trying some features of java String 
import java.io.*;
class StrPalindrome10{
    public static void main(String[] args)throws Exception{
        InputStreamReader ir = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(ir);

        System.out.println("enter String:");
        String str = br.readLine();

        String rev = "";
        for(int i = str.length()-1;i>=0;i--){
            rev = rev+ str.charAt(i);
        }
    
    if(str.equals(rev)){
        System.out.println("The string is palindrome:");
    }
    else{
        System.out.println("The string is not palindrome:");
    }
    }
}