import java.io.*;
class first{
    public static void main(String[] args)throws Exception{
       FileWriter fw = new FileWriter("std.txt");
       BufferedWriter bw = new BufferedWriter(fw);

       InputStreamReader ir = new InputStreamReader(System.in);
       BufferedReader br = new BufferedReader(ir);

       System.out.println("enter what you want:");
       String text = br.readLine();
       bw.write(text);

       bw.close();

       FileReader fr = new FileReader("std.txt");
       BufferedReader b = new BufferedReader(fr);
       String str;
       while((str=b.readLine())!=null){
        System.out.println(str);
       }
       b.close();
    }
}