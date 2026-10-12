class Student{
    String name;
    int age;

    void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
}

class OOPS{
    public static void main(String[] args){
        Student s = new Student();
        s.name = "kawang";
        s.age = 18;

        s.printInfo();
    }
}
