
package day05;

import java.util.Scanner;
public class largestnumber {
    public static void findLargest(int a, int b) {
        if (a > b) {
            System.out.println("Largest number is: " + a);
        } else if (b > a) {
            System.out.println("Largest number is: " + b);
        } else {
            System.out.println("Both numbers are equal.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int a = sc.nextInt();
        System.out.println("Enter second number:");
        int b = sc.nextInt();
        findLargest(a, b);
    }
}

