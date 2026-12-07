// Calculate an electricity bill based on units consumed.
package day02;
import java.util.Scanner;
public class electricitybillcalculator {
    public static void main(String[] args) {
        System.out.println(".....Electricity Bill.....");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of units:-");
        double units = sc.nextDouble();
        if (units < 0) {
            System.out.println("Units cannot be negative.");
        } else {
            double result = units * 10;
            System.out.println("Your bill is..");
            System.out.println(result);
        }
    }
}