import java.util.Scanner;
public class largest{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       System.out.println("enter two numbers:");
       int a=sc.nextInt();
       int b=sc.nextInt();
       if (a > b) {
            System.out.println(a);
        }
        else if (b > a) {
            System.out.println(b);
        }
        else {
            System.out.println(a);
        }

        sc.close();
    }
}