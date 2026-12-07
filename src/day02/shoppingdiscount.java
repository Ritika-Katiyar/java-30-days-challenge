//Calculate the final shopping amount after applying a discount.
package day02;
import java.util.Scanner;
public class shoppingdiscount {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the shopping amount: ");
        double amount = sc.nextDouble();
        System.out.println("Enter the discount percentage: ");
        double discountPercent = sc.nextDouble();
        if (amount < 0 || discountPercent < 0 || discountPercent > 100) {
            System.out.println("Invalid input! Please enter positive values and discount between 0 and 100.");
        }
        else{
            double discountAmount = (amount * discountPercent)/100.0;
            double finalAmount = amount - discountAmount;
            System.out.println("Discount Amount:-" + discountAmount);
            System.out.println("Final Shopping Amount:-" + finalAmount);
        }



    }
}
