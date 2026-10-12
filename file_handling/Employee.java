import java.io.*;// this is important
class Employee{
    public static void main(String[] args)throws Exception{
        FileWriter fw = new FileWriter("Emp.txt");
        BufferedWriter bw = new BufferedWriter(fw);

        InputStreamReader ir = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(ir);

        System.out.println("enter id:");
        int id = Integer.parseInt(br.readLine());
        bw.write(String.valueOf(id));
        bw.write("\n");

        System.out.println("enter name:");
        String n = br.readLine();
        bw.write(n);
        bw.write("\n");

        System.out.println("enter dob:");
        double dob = Double.parseDouble(br.readLine());
        bw.write(String.valueOf (dob));
        bw.write("\n");

        System.out.println("enter phone:");
        long ph= Long.parseLong(br.readLine());
        bw.write(String.valueOf(ph));
        bw.write("\n");

        bw.close();

        FileReader fr = new FileReader("Emp.txt");
        BufferedReader b = new BufferedReader(fr);
        String s;
        while((s=b.readLine())!=null){
            System.out.println(s);
        }
        b.close();
    }
}