import java.util.Scanner;

public class MeanDemo {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Enter first number: ");
        double a = in.nextDouble();

        System.out.println("Enter second number: ");
        double b = in.nextDouble();

        System.out.println("Enter third number: ");
        double c = in.nextDouble();

        double mean = (a + b + c) / 3;

        System.out.println("Mean = " + mean);

        in.close();
    }
}
