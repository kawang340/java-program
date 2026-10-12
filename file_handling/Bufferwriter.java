import java.io.*;
class Bufferwriter{
    public static void main(String[] args)throws Exception{
        FileWriter fw = new FileWriter("buffer.txt");
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write("hello buffer");
         bw.write("\n");
        bw.write("hii");
       
        bw.close();
    }
}