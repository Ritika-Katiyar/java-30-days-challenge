package day01;
import java.util.Scanner;
public class posnegzero {
    public static void main(String[] args) {
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num>0){
                System.out.println("Positive:-"+num);
        }
        else if(num<0){
            System.out.println("Negative:-"+num);
            }
        else{
            System.out.println("Zero:-"+num);
        }
    }
}
