// 3 Demonstrate logical operators (&&, ||, !).

import java.util.Scanner;

public class Basic5 {
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Number A");
    int a=sc.nextInt();
    System.out.println("Enter Number B");
    int b=sc.nextInt();
    System.out.println("Enter Number C");
    int c=sc.nextInt();

    if(a>b && a>c){
        System.out.println("A is Greatest");
    }

    else if(b>a && b>c){
        System.out.println("B is Greatest");
    }

    else if(c>a && c>b){
        System.out.println("C is Greatest");
    }
 }   
}
