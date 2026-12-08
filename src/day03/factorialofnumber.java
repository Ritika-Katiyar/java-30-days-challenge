package day03;
import java.util.Scanner;
public class factorialofnumber {
    public static void main(String[] args){
        System.out.println("Enter a number:-");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int fact = 1;
        for(int i = 1; i<=num; i++) {
            fact = fact * i;
        }
            System.out.println("Factorial of a number " + num + " is:-" + fact);
    }
}
