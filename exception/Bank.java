// user define exception
  
class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String s){
        super(s);
    }
}

  public class Bank{
    public static void main(String[] args){
        int balance= 4000;
        int withdraw =7000;

        try{
            if(withdraw>balance){
                throw new InsufficientBalanceException("Insufficient balance");
            }
            balance = balance-withdraw;

            System.out.println("withdraw successfull");
            System.out.println("reamaining balance:"+balance);
        }
        catch(InsufficientBalanceException e){
            System.out.println(e);
        }
    }
  }