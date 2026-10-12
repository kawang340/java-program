// string features
import java.util.*;
 public class Stirngs{
    public static void main(String[] args){
        concatenation

        String fname = "ryan";
        String lname= "tamang";
        String fullname = fname +" "+ lname;
        System.out.println(fullname);
        System.out.println(fullname.length());// length

        // charAt 
        for(int i = 0 ;i<fullname.length();i++){
            System.out.println(fullname.charAt(i));
        }

        compare strings
        s1>s2 = positive value
        s1==s2 : 0
        s2<s2 = negative value

        String name1 = "kawang";
        String name2 = "ryan";
        if(name1.compareTo(name2)==0){
            System.out.println("Strings are equal");
        }
        else{
            System.out.println("Strings are not equal");
        }

        // to take out string

        String sentence =  "my name is tony";
        String name = sentence.substring(3,7);
        System.out.println(name);
    }
 }