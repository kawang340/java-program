// multiple try catch
 class Multry{
    public static void main(String[] args){
        try{
            int a = 19,b = 0,c;
            c = a/b;
            System.out.println(c);
        }
        catch(ArithmeticException e){
            System.out.println("can't divide by 0");
        }
        try{
            int a[]={35,23,42};
            System.out.println(a[6]);
        }
        catch(ArrayIndexOutOfBoundsException b){
            System.out.println("beyond teh array list");
        }
    }
 }