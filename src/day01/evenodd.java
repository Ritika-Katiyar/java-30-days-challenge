package day01;
import java.util.Scanner;
public class evenodd {
    public static void main(String [] args){
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num%2==0){
            System.out.println("Even number:-"+num);
        }
        else{
            System.out.println("Odd number:-"+num);
        }
    }
}
