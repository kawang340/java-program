
import java.io.*;
import java.util.Scanner;

class Copyfile17 {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        // Writing student record into std.txt
        FileWriter fw = new FileWriter("std.txt");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();

        fw.write("Name: " + name + "\n");
        fw.write("Age: " + age + "\n");
        fw.write("Grade: " + grade + "\n");

        fw.close();

        // Copying content from std.txt to std1.txt
        FileReader fr = new FileReader("std.txt");
        BufferedReader br = new BufferedReader(fr);

        FileWriter fw1 = new FileWriter("std1.txt");

        String line;

        while ((line = br.readLine()) != null) {
            fw1.write(line + "\n");
        }

        br.close();
        fw1.close();

        // Displaying content of std1.txt
        FileReader fr1 = new FileReader("std1.txt");
        BufferedReader br1 = new BufferedReader(fr1);

        System.out.println("\nStudent Record:");

        while ((line = br1.readLine()) != null) {
            System.out.println(line);
        }

        br1.close();
        sc.close();
    }
}
