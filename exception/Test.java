class Test{
    public static void main(String[] args){
        System.out.println("ok ahile samma ta thikai xa");
        int a=10,b=0,c;
        try{
            c = a/b;
            System.out.println( c);
        }
        catch(ArithmeticException e){
            System.out.println("can't divide by 0");
        }
        finally{
            System.out.println("it will always run no one can stop it");
        }
    }
}