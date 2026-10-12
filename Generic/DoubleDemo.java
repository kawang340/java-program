// trying to create generic class with two parameter types or what it calls?
class TwoGen<T,V>{ // suggestion: use paramater type as Capital letter
    T age;
    V name;
    TwoGen(T age, V name){
        this.age = age;
        this.name = name;
    }
    void display(){
        System.out.println("age is:"+age);
        System.out.println("name is:"+name);
    }
}
  class DoubleDemo{
    public static void main(String[] args){
        TwoGen<Integer, String> tg = new TwoGen<>(18,"ryan");
        tg.display();
    }
  }