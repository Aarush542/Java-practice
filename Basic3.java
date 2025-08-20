// 1 Check if a number is greater than 100.

import java.util.Scanner;

public class Basic3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number to check");
        int a=sc.nextInt();
        int num=100;
        if(a>num){
            System.out.println("Number is greater than 100");
        }

        else{
            System.out.println("Number is not greater than 100");
        }
    }
}
