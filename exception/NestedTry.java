// using nested try block

class NestedTry{
    public static void main(String[] args){
        try{
            int a = 10,b=0,c;
            c=a/b;
            System.out.println(c);

            try{
                int n[]={23,34,34};
                System.out.println(n[4]);
            }
            catch(ArrayIndexOutOfBoundsException x){
                System.out.println("can't access a[4]");
            }
        }
        catch(ArithmeticException e){
            System.out.println("can't divide by 0");
        }
    }
}