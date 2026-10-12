import java.io.File;

class DirectoryContent {
    public static void main(String[] args) {

        File dir = new File(".");

        String[] files = dir.list();

        System.out.println("Contents of directory:");

        for (String file : files) {
            System.out.println(file);
        }
    }
}