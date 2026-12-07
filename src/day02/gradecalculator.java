//Calculate percentage of 5 subjects and display the grade.
package day02;
import java.util.Scanner;
public class gradecalculator {
    public static void main(String[] args) {
        System.out.println("Enter the marks of 5 subjects:- ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter maths marks:-");
        double maths = sc.nextDouble();
        System.out.println("Enter english marks:-");
        double english = sc.nextDouble();
        System.out.println("Enter java marks:-");
        double java = sc.nextDouble();
        System.out.println("Enter deco marks:-");
        double deco = sc.nextDouble();
        System.out.println("Enter ob marks:-");
        double ob = sc.nextDouble();
        double percentage;
        double sum = maths + english + java + deco + ob;
        System.out.println("Sum" + sum);
        percentage = (sum / 500) * 100;
        System.out.println("Percentage:-" + percentage + "%.");
        if (percentage >= 80){
            System.out.println("A grade");
        }
        else if(percentage >=70 && percentage<80){
            System.out.println("B grade");
        }
        else if(percentage>=55 && percentage<70){
            System.out.println("C grade");
        }
        else if(percentage>=33 && percentage<55){
            System.out.println("D grade");
        }
        else{
            System.out.println("Fail.");
        }
    }
}
