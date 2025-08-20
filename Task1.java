// Write a program to take name & age from user and print:

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Name");
        String a=sc.nextLine();
        System.out.println("Enter Age");
        int b=sc.nextInt();
        System.out.println("My Name is "+a+" and my Age is "+ b);
    }
}
