import java.io.*;

class Count14 {
    public static void main(String[] args) throws Exception {

        FileReader fr = new FileReader("data.txt");

        int ch;
        int count = 0;

        while ((ch = fr.read()) != -1) {
            count++;
        }

        fr.close();

        System.out.println("Total number of characters: " + count);
    }
}