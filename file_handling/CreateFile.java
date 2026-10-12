import java.io.*;
class CreateFile{
    public static void main(String[] args)throws Exception{
        File f = new File("D:\\Kawang jit\\java\\file_handling\\std.txt");
        if(f.createNewFile()){
            System.out.println("file created");
        }else{
            System.out.println("file is already created");
        }
    }
}