import java.io.*; // after this program as far as i know is that buffered reader read all at once unlike fileReader
class BufReader{
    public static void main(String[] args)throws Exception{
        FileReader fr = new FileReader("try.txt");
        BufferedReader br = new BufferedReader(fr);
        String line;
        while((line=br.readLine())!= null){
            System.out.println(line);
        }
        br.close();
    }
}