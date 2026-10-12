import java.io.*;
class NewTry{
    public static void main(String[] args)throws IOException{
        File f = new File("try.txt");
        if(f.createNewFile())
        {
            System.out.println("File is created");
        }
        else{
            System.out.println("File is already created");
        }
    }
}