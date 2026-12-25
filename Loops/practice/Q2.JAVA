import java.util.*;
// write a java program to check wheather a character is upperCase,LowerCase,digit,special character;
class Q2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Character:");
        char ch = sc.nextInt().AtChar(0);
        if ( ch >= 0 && ch <=9){
            System.out.println("Number");
        }
        else if( ch >= 'A' && ch <= 'Z'){
            System.out.println("UpperCase");
        }
        else if( ch >= 'a' && ch <= 'z'){
            System.out.println("LowerCase");
        }
        else{
            System.out.println("Character");
        }
}
}