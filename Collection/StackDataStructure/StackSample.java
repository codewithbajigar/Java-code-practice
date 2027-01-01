package Collection.StackDataStructure;
import  java.util.*;
public class StackSample {
   public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        System.out.println("Is stack empty: " + stack.empty());
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        System.out.println("Stack after pushes: " + stack);
        System.out.println("Top element (peek): " + stack.peek());
        int poppedItem = stack.pop();
        System.out.println("Popped element: " + poppedItem);
        System.out.println("Stack after pop: " + stack);
        System.out.println("Position of 30 from top: " + stack.search(30));
        System.out.println("Position of 10 from top: " + stack.search(10));
        System.out.println("Position of 99 from top: " + stack.search(99)); 
        System.out.println("Current size: " + stack.size());
        System.out.println("Contains 20: " + stack.contains(20));
        stack.clear();
        System.out.println("Is stack empty after clear: " + stack.empty());
    }
}
