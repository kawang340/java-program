import java.io.*;
class BufferedRead{
    public static void main(String[] args)throws Exception{
    FileReader fr = new FileReader("buffer.txt");
    BufferedReader br = new BufferedReader(fr);
    String c;
    while((c= br.readLine())!=null){
        System.out.println(c);
    }
    br.close();
    }
}
