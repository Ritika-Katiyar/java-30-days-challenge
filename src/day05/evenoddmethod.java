package day05;
import java.util.Scanner;
public class evenoddmethod {
    public static void  checkNum( int a)
    {
        if(a%2==0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        checkNum(a);
    }
}

