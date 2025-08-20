import java.util.Scanner;

class Car{
    int year;
    int number;
    String model;
}
public class Class1 {
    public static void main(String[] args) {
        Car a= new Car();
        a.year=1998;
        a.number=7533;
        a.model="Kia";

        System.out.println(a.year);
        System.out.println(a.number);
        System.out.println(a.model);
        
    }
}
