package day02;
import java.util.Scanner;
public class triangletype {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first side :- ");
        double a = sc.nextDouble();
        System.out.println("Enter second side :- ");
        double b = sc.nextDouble();
        System.out.println("Enter third side :- ");
        double c = sc.nextDouble();
        if (a <= 0 || b <= 0 || c <= 0 || (a + b <= c) || (a + c <= b) || (b + c <= a)) {
            System.out.println("Not a valid triangle.");
        } else if (a == b && b == c) {
            System.out.println("Equilateral Triangle");
        } else if (a == b || b == c || a == c) {
            System.out.println("Isosceles Triangle");
        } else {
            System.out.println("Scalene Triangle");
        }
    }
}

