package day03;
import java.util.Scanner;
public class reversenumber {
    public static void main(String[] args){
       System.out.println("Enter the number:-");
       Scanner sc = new Scanner(System.in);
       int num = sc.nextInt();
       int rev = 0;
       while(num>0){
          int  digit = num %10;
           rev = rev * 10 + digit;
           num = num /10;
       }
       System.out.println("Reverse number is:-" + rev);
    }
}
