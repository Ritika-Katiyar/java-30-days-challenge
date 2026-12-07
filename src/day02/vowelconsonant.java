// Check whether an entered character is a vowel or consonant.
package day02;
import java.util.Scanner;
public class vowelconsonant {
    public static void main(String[] args){
        System.out.println("Enter the character");
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        if(ch == 'a'|| ch == 'e'|| ch == 'i'|| ch == 'o'|| ch == 'u'||
                ch == 'A'|| ch =='E'|| ch =='I'|| ch =='O'|| ch =='U'){
            System.out.println(ch + " is a vowel.");
        }
        else if(Character.isLetter(ch)){
            System.out.println(ch + " is a consonant.");
        }
        else{
            System.out.println(ch + " is not an alphabet.");
        }
    }
}
