import java.io.*;
class Mam{
    <t> void meth(t value){
        System.out.println("value is:"+value);
    }
}
class Genmeth{
    public static void main(String[] args){
        Mam m= new Mam();
        m.meth(30);
        
    }
}