// 2 Check if a number is even or odd.

import java.util.Scanner;

public class Basic7 {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Number");
    int a=sc.nextInt();
    if(a%2==0){
        System.out.println("Even");
    }

    else if(a%2!=0){
        System.out.println("odd");
    }
}    
}
