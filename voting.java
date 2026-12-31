import java.util.Scanner;

public class voting {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter age:");
        int age = sc.nextInt();

        if (age < 0) {
            System.out.println("Invalid");
        }
        else if (age >= 18) {
            System.out.println("Eligible");
        }
        else {
            System.out.println("Not eligible");
        }

        sc.close();
    }
}
