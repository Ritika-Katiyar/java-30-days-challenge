package day01;
import java.util.Scanner;
public class divisibleby5{
    public static void main(String[] args)
    {
        System.out.println("check number is divisible by 5 or not ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:-");
        int a = sc.nextInt();
        if(a%5==0)
        {
            System.out.println("Number is divisible by 5");
        }
        else{
            System.out.println("Number is not divisible by 5");
        }
    }
}
