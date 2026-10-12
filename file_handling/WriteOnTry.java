import java.io.*;
class WriteOnTry{
    public static void main(String[] args)throws Exception{
        FileWriter fw = new FileWriter("try.txt");
        fw.write("tyring to write on file");
        fw.close();
        System.out.println("data written successfully");
    }
}

