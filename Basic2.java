// 2 Take input of two numbers and print their sum, difference, product, and quotient.

import java.util.Scanner;

public class Basic2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a");
        int a=sc.nextInt();
        System.out.println("Enter b");
        int b=sc.nextInt();
        System.out.println("Sum" + (a+b));
        System.out.println("Difference " + (a-b));
        System.out.println("Product "+ a*b);
        System.out.println("Quotient "+ a/b);

    }
}
