package day03;
import java.util.Scanner;
public class countdigits {
    public static void main(String [] args){
        System.out.println("Enter the number:-");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int count = 0;
        if(num == 0){
            count = 1;
        }
        while(num!= 0){
            num = num/10;
            count ++;
        }
        System.out.println("Total digits:-" + count);
    }
}
