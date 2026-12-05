import java.util.Scanner;

class Person {
    int age;

    void checkAge(int age) throws Exception {

        if (age < 0) {
            throw new Exception("Age cannot be negative!");
        }

        this.age = age;
        System.out.println("Age is: " + age);
    }
}

class Person8 {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = s.nextInt();

        Person p = new Person();

        try {
            p.checkAge(age);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}