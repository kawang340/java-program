// after Actualtry  i am trying to do that one program again 
import java.io.*;
class Student{
    public static void main(String[] args)throws Exception{
        // creating a file
        FileWriter fw = new FileWriter("details.txt");
        BufferedWriter bw = new BufferedWriter(fw);
        InputStreamReader  ir = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(ir);

        System.out.println("enter name:");
        String name = br.readLine();
        bw.write(name);
        bw.write("\n");
        
       
        System.out.println("enter address:");
        String add = br.readLine();
        bw.write(add);
        bw.write("\n");

        System.out.println("enter roll:");
        int r = Integer.parseInt(br.readLine()); //br.readLine just take string apparently  so  if want to take int should convert it.
        bw.write(String.valueOf(r));
        bw.close(); // important practice
         

         // reading file
         FileReader fr = new FileReader("details.txt");
         BufferedReader b = new BufferedReader(fr);
         String details;

         while((details = b.readLine())!=null){
            System.out.println(details);
         }
        fr.close();

        
    }
}