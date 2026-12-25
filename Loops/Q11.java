package Loops;
// check wheather a character is vowel or consonant using switch.

import java.util.Scanner;

public class Q11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character(a-z or a-z) : ");
        char ch = sc.next().toLowerCase().charAt(0);
        switch (ch) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println(ch+" is Vowel.");
                break;
        
            default:
                System.out.println(ch + " is Consonant.");
                break;
        }
        sc.close();
        
    }
}
