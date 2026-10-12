import java.io.*;

class all{
    public static void main(String[] args)throws Exception{
        FileWriter fw = new FileWriter("std.txt");
        BufferedWriter bw = new BufferedWriter(fw);

        InputStreamReader ir = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(ir);

        System.out.println("enter name:");
        String  s = br.readLine();
        bw.write(s);
        bw.write("\n");

         System.out.println("enter age:");
        int  a = Integer.parseInt(br.readLine());
        bw.write(String.valueOf(a));
        bw.write("\n");
        
        bw.close();
         // lets see
       FileReader fr = new FileReader("std.txt");
       FileWriter fw2 = new FileWriter("std1.txt");

       int ch;
       while((ch=fr.read())!=-1){
         fw2.write(ch);
        }
        fr.close();
        fw2.close();

        FileReader fr2 = new FileReader("std1.txt");
        BufferedReader brr = new BufferedReader(fr2);

        String str;
        while((str=brr.readLine())!=null){
            System.out.println(str);
        }
        brr.close();

        
    }
}