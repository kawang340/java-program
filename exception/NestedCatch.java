// nested catch block
class NestedCatch{
    public static void main(String[] args){
        try{
            System.out.println(10/0);
        }
        catch(Exception e){
            System.out.println("cant divide by 0");

            try{
                int a[]={23,13,42,42};
                System.out.println(a[4]);
            }  
                catch(ArrayIndexOutOfBoundsException x){
                    System.out.println("there is no a[4]");
                }
          }
    }
}