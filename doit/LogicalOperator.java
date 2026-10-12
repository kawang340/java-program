class LogicalOperator {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        // Logical AND
        System.out.println("(a > 5) && (b < 10) = " + ((a > 5) && (b < 10)));

        // Logical OR
        System.out.println("(a > 15) || (b < 10) = " + ((a > 15) || (b < 10)));

        // Logical NOT
        System.out.println("!(a > 5) = " + (!(a > 5)));
    }
}