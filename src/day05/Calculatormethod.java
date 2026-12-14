package day05;
import java.util.Scanner;
public class Calculatormethod {
    public static int add(int a , int b){
        return a+b;
    }
    public static int sub(int a , int b){
        return a-b;
    }
    public static int mul(int a , int b){
        return a * b;
    }
    public static double divide(int a, int b){
        return (double)a/b;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of a :-");
        int a = sc.nextInt();
        System.out.println("Enter value of b :-");
        int b = sc.nextInt();
        System.out.println("1. Addition.");
        System.out.println("2. Subtraction.");
        System.out.println("3. Multiplication.");
        System.out.println("4. Division.");
        System.out.println("Enter your choice:-");
        int choice = sc.nextInt();
        switch (choice){
            case 1:
                System.out.println("Result:-" + add(a,b));
                break;
            case 2:
                System.out.println("Result:-" + sub(a,b));
                break;
            case 3:
                System.out.println("Result:-" + mul(a,b));
                break;
            case 4:
                if (b != 0) {
                    System.out.println("Result = " + divide(a, b));
                } else {
                    System.out.println("Cannot divide by zero.");
                }
                break;
            default:
                System.out.println("Invalid choice please enter a or b ");
    }
    }
}
