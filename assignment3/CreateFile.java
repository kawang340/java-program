import java.io.*;

class CreateFile {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("data.txt");

            fw.write("Hello");

            fw.close();

            System.out.println("Data written successfully.");
        }
        catch (IOException e) {
            System.out.println("An error occurred: " + e);
        }
    }
}