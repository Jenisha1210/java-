
import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = in.nextInt();

        in.nextLine(); // Consume leftover newline

        System.out.print("Enter your name: ");
        String name = in.nextLine();

        System.out.println(name + ": " + age);

        in.close();
    }
}
