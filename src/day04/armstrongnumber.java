package day04;
import java.util.Scanner;
public class armstrongnumber {
    public static void main(String[] args){
        System.out.println("Enter the number:-");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num;
        int sum = 0;
        while(num>0){
            int digit = num % 10;
            sum = sum + digit*digit*digit;
            num = num / 10;
        }
        if(sum == temp){
            System.out.println("Armstrong number.");
        }
        else{
            System.out.println("Not Armstrong number.");
        }
    }
}
