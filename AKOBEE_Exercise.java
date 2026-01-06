import java.util.Scanner;
public class AKOBEE_Exercise {

    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);
        System.out.println("Enter 1st Number");
        int num1 = sc.nextInt();

        System.out.println("Enter 2nd Number");
        int num2 = sc.nextInt();

        System.out.println("Enter 3rd Number");
        int num3 = sc.nextInt();

        System.out.println("Enter 4th Number");
        int num4 = sc.nextInt();

        System.out.println("Enter 5th Number");
        int num5 = sc.nextInt();

        System.out.println("the total sum will be: ");
        int sum = num1 + num2 + num3 + num4 + num5;

        System.out.println(sum);

        float  fix = 500;
        int  per = 100;

        System.out.println("the percentage of 5 subject will be :");

        System.out.println(sum/fix * per);





    }
}
