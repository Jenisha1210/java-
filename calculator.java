import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two numbers:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        System.out.println("Enter choice (1-Add, 2-Divide):");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Result: " + (a + b));
        }
        else if (choice == 2) {
            if (b == 0) {
                System.out.println("Zero divisor");
            }
            else {
                System.out.println("Result: " + (a / b));
            }
        }
        else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
