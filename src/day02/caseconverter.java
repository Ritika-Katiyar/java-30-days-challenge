package day02;
import java.util.Locale;
import java.util.Scanner;
public class caseconverter {
    public static void main(String[] args){
        System.out.println("Enter the String");
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        System.out.println("1 for Uppercase to Lowercase.");
        System.out.println("2 for Lowercase to Uppercase.");
        System.out.println("Enter your choice (1 or 2):-");
        int choice = sc.nextInt();
        if(choice==1){
            System.out.println(input.toLowerCase());
        }
        else if(choice ==2){
            System.out.println(input.toUpperCase());
        }
        else{
            System.out.println("Invalid choice..");
        }
    }
}
