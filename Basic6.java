// 1 Check if a number is positive, negative, or zero.

import java.util.Scanner;

public class Basic6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number ");
        int a=sc.nextInt();
        if(a>0){
            System.out.println("Positive Number");
        }

        else if(a<0){
            System.out.println("Negative Number");
        }

        else if(a==0){
            System.out.println("Zero Number");
        }
    }
}
