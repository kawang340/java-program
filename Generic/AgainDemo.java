class Again{
  <t extends Number> void display(t a,t b){
    double c = a.doubleValue() + b.doubleValue();
    System.out.println("sum is:"+c);
  }
}
 class AgainDemo{
  public static void main(String[] args){
    Again a = new Again();
    a.display(5,6);

  }
 }