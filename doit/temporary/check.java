import java.util.Scanner;
class person{
    int age;
    void checkAge(int age)throws Exception{
        if(age<0){
            throw new Exception("age cannot be negative");
        }
        this.age = age;
        System.out.println("you enter:"+age);
    }
}
class check{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter age:");
        int n = s.nextInt();
        person p = new person();
        try{
            p.checkAge(n);
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

}