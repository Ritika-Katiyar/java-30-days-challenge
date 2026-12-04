package day01;
import java.util.Scanner;
public class largestoftwo {
    public static void main(String[] args){
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value for a");
        int a = sc.nextInt();
        System.out.println("Enter value for b");
        int b = sc.nextInt();
        if(a==b){
            System.out.println("Both number are equal.");
        }
        else if(a>b){
            System.out.println("a is larger than b");
        }
        else{
            System.out.println("b is larger than a");
        }
    }
}
