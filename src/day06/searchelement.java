package day06;
import java.util.Scanner;
public class searchelement {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("enter the size");
         int size = sc.nextInt();
         int num[] = new int[size];
         System.out.println("Enter the values");
         for(int i =0;i<size;i++){
             num[i]= sc.nextInt();
            }
         System.out.println("Enter the value for X");
            int X = sc.nextInt();
            for(int i =0;i<num.length;i++)
            {
                if(num[i]==X)
                {
                    System.out.println("x found at index "+i);
                }
            }
     }
}

