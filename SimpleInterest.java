  import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double principal = in.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double rate = in.nextDouble();

        System.out.print("Enter Time (in years): ");
        double time = in.nextDouble();

        double si = (principal * rate * time) / 100;

        System.out.println("Simple Interest = " + si);

        in.close();
    }
}
