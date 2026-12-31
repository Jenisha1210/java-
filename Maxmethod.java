import java.util.Scanner;

public class Maxmethod {

    static int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        int result = max(num1, num2);

        System.out.println(result);

        sc.close();
    }
}