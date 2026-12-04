package day01;
import java.util.Scanner;
public class divisibleby5and11 {
    public static void main(String[] args){
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num%5==0 && num%11==0){
            System.out.println("Number is divisible by 5 and 11");
        }
        else{
            System.out.println("Number not divisible by 5 and 11");
        }
    }
}
