// 2 Take two numbers and check which one is larger.

import java.util.Scanner;

public class Basic4 {
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Number 1");
    int a =sc.nextInt();
    System.out.println("Enter Number 2");
    int b=sc.nextInt();

    if(a>b){
        System.out.println("Number 1 is greater");
    }

    else{
        System.out.println("Number 2 is greater");
    }
 }   
}
