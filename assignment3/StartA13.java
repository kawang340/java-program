import java.util.Scanner;

class StartA13{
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

        // Displaying names starting with A
        System.out.println("\nNames starting with A:");

        for (int i = 0; i < n; i++) {
            if (name[i].startsWith("A")) {
                System.out.println(name[i]);
            }
        }
    }
}