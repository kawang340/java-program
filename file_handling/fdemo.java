import java.io.*;
class fdemo{
    public static void main(String[] args)throws Exception{
        FileWriter fw = new FileWriter("std.txt");
        fw.write("hello");
        fw.close();
         System.out.println("Data written successfully.");
    }
}