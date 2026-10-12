import java.io.*;
class BufferewriterDemo{
    public static void main(String[] argss)throws Exception{
        FileWriter fw = new FileWriter("try.txt");
      BufferedWriter bw = new BufferedWriter(fw);
      bw.write("hello");
      bw.close();
    }
}