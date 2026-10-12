import java.io.*;
class Directory{
    public static void main(String[] args)throws Exception{
        File dir = new File(".");
        String[] files = dir.list();
        System.out.println("contents of directory:");
        for(String file: files){
            System.out.println(file);
        }

    }
}