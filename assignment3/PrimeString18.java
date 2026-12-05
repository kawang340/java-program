
import java.io.*;
import java.util.Scanner;

class PrimeString18 {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int len = str.length();
        int count = 0;

        // Checking whether length is prime or not
        for (int i = 1; i <= len; i++) {
            if (len % i == 0) {
                count++;
            }
        }

        // Writing into respective files
        if (count == 2) {
            FileWriter fw = new FileWriter("prime.txt");
            fw.write(str);
            fw.close();

            System.out.println("String written into prime.txt");
        }
        else {
            FileWriter fw = new FileWriter("composite.txt");
            fw.write(str);
            fw.close();

            System.out.println("String written into composite.txt");
        }

        sc.close();
    }
}
