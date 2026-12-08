package day03;
import java.util.Scanner;
public class rightangledtriangle {
    public static void main(String[] args){
        System.out.println("Enter the number:-");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for(int i =1; i<=num;i++){
            for(int j = 1;j<=i-1;j++){
                System.out.print( j );
            }
            System.out.println(" ");
        }
    }
}

