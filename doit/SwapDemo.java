class SwapDemo{
    public static void main(String[] args){
        int a = 5;
        int b = 6;
        int temp;
        System.out.println("before a is:"+a);
        System.out.println("b is:"+b);

        temp = a;
        a= b;
        b= temp;

        System.out.println("a is:"+a);
        System.out.println("b is:"+b);
    }
}