import java.util.Scanner;

public class qualityflag {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter missing count:");
        int missing = sc.nextInt();

        System.out.println("Enter total count:");
        int total = sc.nextInt();

        if (total <= 0 || missing < 0 || missing > total) {
            System.out.println("Invalid");
        }
        else if ((double) missing / total >= 0.1) {
            System.out.println("Review");
        }
        else {
            System.out.println("OK");
        }

        sc.close();
    }
}
