// number foramt exception
class  Number{
    public static void main(String[] args){
        String str= "hello";//"124";
        try{
      int a = Integer.parseInt(str);
       System.out.println(a);// it will not be executed
       System.out.println("String number formatException");// it also will not executed
        }
        catch(NumberFormatException n){
            System.out.println("String" +str+"cannot be coverted to integer");
        }
    }

}