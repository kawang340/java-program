import java.io.*;// program to count the number of character in file
class readcount{
    public static void main(String[] args)throws Exception{
        FileReader fr = new FileReader("hello.txt");
        int ch,i=0;

        while((ch=fr.read())!=-1){
            i++;
        }
        System.out.println(i);
        fr.close();
    }
}