  import java.util.Scanner;

public class Gradecalc{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks of 5 subjects:");
	System.out.println("Enter subject 1 marks :");
        int s1 = sc.nextInt();

	System.out.println("Enter subject 2 marks :");
        int s2 = sc.nextInt();

	System.out.println("Enter subject 3 marks :");
        int s3 = sc.nextInt();

	System.out.println("Enter subject 4 marks :");
        int s4 = sc.nextInt();

	System.out.println("Enter subject 5 marks :");
        int s5 = sc.nextInt();

        int total = s1 + s2 + s3 + s4 + s5;

        double percentage = (double) total / 500 * 100;

        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage);

        if (percentage > 90) {
            System.out.println("Grade: O");
        }
        else if (percentage > 80) {
            System.out.println("Grade: A");
        }
        else if (percentage > 70) {
            System.out.println("Grade: B");
        }
        else if (percentage > 60) {
            System.out.println("Grade: C");
        }
        else if (percentage > 50) {
            System.out.println("Grade: D");
        }
        else {
            System.out.println("Grade: Fail");
        }

        sc.close();
    }
}
