class balanceException extends Exception{
    balanceException(String s){
    super(s);
    }
}
public class userdefine{
    public static void main(String[] args){
        int balance = 300;
        int withdraw = 400;
        try{
        if(withdraw>balance){
           throw new balanceException("insufficient balance");
        }
        balance = balance-withdraw;
        System.out.println("withdraw successful");
        System.out.println("balance:"+balance);
        }
        catch(balanceException e){
        System.out.println(e);
    }
    }
}