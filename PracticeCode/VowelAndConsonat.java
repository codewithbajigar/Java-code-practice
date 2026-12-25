// write a java program to wheather a character is a vowel or consonant using the conditional operator.

import java.util.Scanner;

public class VowelAndConsonat {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter A Character : ");
        char ch = sc.next().toLowerCase().charAt(0);
        String a = "Vowel";
        String b = "Consonant";
        String result = (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o'  || ch == 'u')?a:b;
        System.out.println(result);
        sc.close();
    }

    
}