package Loops;

import java.util.Scanner;

// calculate the grade of a student using the else -if ladder 90-100 A++, 80-89 A, 70-79 B, 60-69 C,40-49 D, Below 40 fail.
public class Q6 {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your marks:");
        int marks = sc.nextInt();
        if(marks>100 || marks<0){
            System.out.println("Invalid marks");
        }
        else if(marks>=90){
            System.out.println("Grade A++.");
        }
        else if(marks>=80){
            System.out.println("Grade A.");
        }
        else if(marks>70){
            System.out.println("Grade B.");
        }
        else if(marks>60){
            System.out.println("Grade D.");
        }
        else{
            System.out.println("Fail.");
        }
        sc.close();
    }
    
}
