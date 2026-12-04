package day01;
import java.util.Scanner;
public class simplecalculator {
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
        System.out.println("Simple Calculator");
        System.out.println("Enter the first value:");
        double a = sc.nextDouble();
        System.out.println("Enter the second value:");
        double b = sc.nextDouble();
        System.out.println("Enter Operator:-(+,-,*,/,%");
        char operator = sc.next().charAt(0);
        double result;
        switch(operator){
            case'+': result = a+b;
            System.out.println("a+b="+result);
            break;
            case'-': result = a-b;
            System.out.println("a-b="+result);
            break;
            case'*': result = a*b;
            System.out.println("a*b="+result);
            break;
            case'/': result = a/b;
            System.out.println("a/b="+result);
            break;
            case'%': result = a%b;
            System.out.println("a%b="+result);
            break;
            default: System.out.println("Invalid operator");
        }
    }

}
