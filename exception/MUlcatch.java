// multiple catch block

class MUlcatch{
    public static void main(String[] args){
        try{
            int a = 10,b=2,c;
            c=a/b;
            System.out.println(c);

            int k[]={34,23,53};
            System.out.println(k[0]);

            String s = "124";
            int v =Integer.parseInt(s);
            System.out.println(v);

            String str = null;
            System.out.println(str.toUpperCase());

        }
        catch(ArithmeticException e){
           System.out.println("ArithmeticException");
        }
        catch(ArrayIndexOutOfBoundsException a){
            System.out.println("ArrayIndexoutOfBounds");
        }
        catch(NumberFormatException n){
            System.out.println("Number exception");
        }
        catch(Exception x){
            System.out.println("this is super exception");
        }
    }
} 