package day06;
import java.util.Scanner;
public class sumAndAverage {
    public static void main(String[] args){
        System.out.println("Enter the values:-");
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Array sum and average are:");

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
            System.out.println("Sum ="+sum);
            double avg = (double)sum / arr.length;
            System.out.println("Average =" +avg);

    }
}
