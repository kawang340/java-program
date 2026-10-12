import java.io.*;
class Fread{
    public static void main(String[] args)throws Exception{
        FileReader fr = new FileReader("std.txt");
        int ch;// filereader return character value not char
    
     while((ch=fr.read())!=-1){
         System.out.println((char) ch);// so we need to change it to char later
     }
    }
}