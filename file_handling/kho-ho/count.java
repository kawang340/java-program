import java.io.*;
class count{
    public static void main(String[] args)throws Exception{
       FileWriter fw = new FileWriter("hello.txt");
       BufferedWriter bw = new BufferedWriter(fw);
       bw.write("k xa");
       bw.close();
    }
}