package day04;
import java.util.Scanner;
public class perfectnumber {
    public static void main(String[] args){
        System.out.println("Enter a number:-");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 0;
        for(int i = 1;i<num;i++) {
            if (num % i == 0) {
                sum = sum + i;
            }
        }
            if(sum == num){
                System.out.println("Perfect number.");
            }
            else{
                System.out.println("Not perfect number.");

        }
    }
}
