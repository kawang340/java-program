import java.io.*;
class ReadTry{
    public static void main(String[] args)throws Exception{
      FileReader fr = new FileReader("try.txt");
      int ch;

      while((ch=fr.read())!=-1){
        System.out.println((char)ch);
      }
    }
}