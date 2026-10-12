// Strings are immutable

import java.util.*;
 class StringsDemo{
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);
   
       //char at index 0
        System.out.println(sb.charAt(0));

        // set char at index
       sb.setCharAt(0,'p');
        System.out.println(sb);

        // insert
        sb.insert(0,'S');
        System.out.println(sb);

        // delete
        sb.delete(1, 2);
        System.out.println(sb);

        //append to add at last 

        sb.append("k");
        System.out.println(sb);

          // it also works just my curiousity
        // int i = sb.length();
        // System.out.println(i);
    
        // sb.insert(sb.length(), 'k'); 
        // System.out.println(sb);
        
 
    }
 }// qn how to set string array in desending order