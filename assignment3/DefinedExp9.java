class InsufficientBalanceException extends Exception {

    InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class DefinedExp9 {
    public static void main(String[] args) {

        int balance = 1000;
        int withdraw = 2000;

        try {
            if (withdraw > balance) {
                throw new InsufficientBalanceException(
                    "Insufficient balance!"
                );
            }

            balance = balance - withdraw;
            System.out.println("Remaining balance: " + balance);
        }

        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}