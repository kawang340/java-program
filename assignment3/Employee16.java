import java.io.*;
import java.util.Scanner;

class Employee16 {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        FileWriter fw = new FileWriter("Emp.txt");

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        fw.write("Employee ID: " + id + "\n");
        fw.write("Employee Name: " + name + "\n");
        fw.write("Address: " + address + "\n");

        fw.close();

        FileReader fr = new FileReader("Emp.txt");
        BufferedReader br = new BufferedReader(fr);

        String line;

        System.out.println("\nEmployee Details:");

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
        sc.close();
    }
}