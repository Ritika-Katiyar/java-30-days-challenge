// Calculate employee bonus based on years of service.
package day02;
import java.util.Scanner;
public class employeebonus {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter employee current salary:-");
        double salary = sc.nextDouble();
        System.out.println("Enter year of services:-");
        int yearOfServices = sc.nextInt();
        if(yearOfServices<0|| salary<0){
            System.out.println("salary and year of services cannot be zero.");
        }
        double bonusPercentage = 0.0;
         if(yearOfServices>=10){
             System.out.println(bonusPercentage = 0.15);
         }
        else if (yearOfServices>=5){
            System.out.println(bonusPercentage = 0.10);
        }
        else if(yearOfServices>=3){
            System.out.println(bonusPercentage = 0.05);
        }
        else{
            System.out.println(bonusPercentage = 0.0);
        }
        double bonusAmount = salary * bonusPercentage;
        double totalSalary = salary + bonusAmount;
        System.out.println("----Calculate bonus Summary:----");
        System.out.println("Year of services:- " + yearOfServices);
        System.out.println("Bonus percentage:- " + bonusPercentage * 100);
        System.out.println("Bonus amount:- " + bonusAmount);
        System.out.println("Total salary " + totalSalary);
    }
}
