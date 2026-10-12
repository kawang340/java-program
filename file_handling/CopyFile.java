import java.io.*;
class CopyFile{
    public static void main(String[] args)throws  IOException{
        FileReader fr = new FileReader("try.txt");
        FileWriter fw = new FileWriter("anoTry.txt");
        
        int ch;
        while((ch=fr.read())!=-1){
            fw.write(ch);
        }
        fr.close();
        fw.close();
        System.out.println("copy successfully:");
    }
}