package day01;
import java.util.Scanner;
public class votingeligible {
    public static void main(String[] args){
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num>=18){
            System.out.println("Eligible for voting.");
        }
        else{
            System.out.println("Not eligible for voting.");
        }
    }
}
