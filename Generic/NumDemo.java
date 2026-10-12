// using generic method to find greatest num amoung three  but this is wrong method

class Num{

    <T>void Calculate(T x, T y, T z){
       if(x>y&&x>z){
        System.out.println("x is greatest:" +x);
       }
      else if(y>x&&y>z){
        System.out.println("y is greatest:"+y);
       }
       else{
         System.out.println("z is greatest:" +z);
       }
    }
}
  class NumDemo{
    public static void main(String[] args){
        Num n = new Num();
        n.<Integer>Calculate(53,43,22);
    }
  }