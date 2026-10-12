class Employee{
    String name;
    int salary;

    public void info(){
        System.out.println(this.name);
        System.out.println(this.salary);
    }
}
class EmployeeDemo{
    public static void main(){
        Employee e = new Employee();
        e.name = "ryan";
        e.salary = 600000;

        e.info();
    }
    
}