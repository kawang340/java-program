import java.util.Scanner;

class Replace12 {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter number of names: ");
        int n = s.nextInt();
        s.nextLine();

        String[] name = new String[n];

        // Accepting names
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            name[i] = s.nextLine();
        }

        // Replacing a with e
        System.out.println("\nNames after replacement:");

        for (int i = 0; i < n; i++) {
            System.out.println(name[i].replace('a', 'e'));
        }
    }
}