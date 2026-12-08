package day03;
import java.util.Scanner;
public class multiplicationtable {
    public static void main(String[] args ){
        System.out.println("Multiplication table:-");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int mul = 1;
        for(int i = 1;i<=num;i++) {
            mul = num * i;
            System.out.println(num+"*"+i+"=" + mul);
        }
    }
}
