package calculation;

public class Calculator {

    public void sum(int a, int b) {
        System.out.println("Sum = " + (a + b));
    }

    public void difference(int a, int b) {
        System.out.println("Difference = " + (a - b));
    }

    public void product(int a, int b) {
        System.out.println("Product = " + (a * b));
    }

    public void division(int a, int b) {
        if (b != 0) {
            System.out.println("Division = " + ((double) a / b));
        } else {
            System.out.println("Cannot divide by zero");
        }
    }
}