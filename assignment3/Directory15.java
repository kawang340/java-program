import java.io.File;

class Directory15 {
    public static void main(String[] args) {

        File f = new File(".");

        String files[] = f.list();

        System.out.println("Contents of the directory:");

        for (String name : files) {
            System.out.println(name);
        }
    }
}