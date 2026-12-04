package day01;
import java.util.Scanner;
public class smallestoftwo{
    public static void main(String[] args) {
        System.out.println("Smallest number between two numbers a and b");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a:-");
        int a = sc.nextInt();
        System.out.println("Enter the value of b:-");
        int b = sc.nextInt();
        if(a<b)
        {
            System.out.println("a is smallest");
        }
        else{
            System.out.println("b is smallest");
        }
    }
}
