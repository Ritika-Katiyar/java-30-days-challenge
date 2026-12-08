package day03;
import java.util.Scanner;
public class palindromenumber {
    public static void main(String[] args) {
        System.out.println("Enter a number:-");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int rev = 0;
        int temp = num;
        while (num > 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
            if (temp == rev) {
                System.out.println("Palindrome number.");
            } else {
                System.out.println("Not Palindrome.");
            }
        }
    }