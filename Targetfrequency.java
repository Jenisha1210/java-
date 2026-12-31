import java.util.Scanner;

public class Targetfrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int count = 0;

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        for (int i = 0; i < n; i++) {
            if (a[i] == target) {
                count++;
            }
        }

        System.out.println(count);

        sc.close();
    }
}