// trying to create, write and read at the same program 
import java.io.*;
class ActualTry{
    public static void main(String[] args)throws Exception{
        // writing on file
        FileWriter fw = new FileWriter("student.txt");// this wil auto create file
        BufferedWriter bw = new BufferedWriter(fw);// to efficently write
        
        // imp thing to take input from keyboard
        InputStreamReader ir = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(ir);

        System.out.println("enter name:");
        String name = br.readLine();
        bw.write(name);
        bw.write("\n");
         

        System.out.println("enter address:");
        bw.write("Nepal");
        bw.write("\n");

        System.out.println("enter roll:");
        bw.write("10");
        bw.write("\n");

        bw.close();

     // reading file
        FileReader fr = new FileReader("student.txt");
        BufferedReader b = new BufferedReader(fr);
        
        String str;
        while((str= b.readLine())!=null){
            System.out.println(str);
        }
        br.close();
    }
}