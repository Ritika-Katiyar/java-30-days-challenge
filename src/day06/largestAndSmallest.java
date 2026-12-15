package day06;
import java.util.Scanner;
public class largestAndSmallest {
    public static void main(String[] args){
        System.out.println("Enter the values:-");
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int largest = arr[0];
        int smallest = arr[0];
        System.out.println("Array Largest and Smallest one:-");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }
                System.out.println("Largest = "+ largest);
                System.out.println("Smallest = " + smallest);


    }
}
