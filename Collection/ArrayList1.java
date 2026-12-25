import  java.util.*;
public class ArrayList1 {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(10);
        list.add(10);
        list.add(10);
        list.add(2,20);
        list.set(3,50);
        list.sort(null);
        System.out.println("Size:"+list.size());
        System.out.println(list);
        Stack<Integer> stack= new Stack<>();
        stack.push(10);
        stack.push(100);
        stack.push(20);
        stack.remove(1);
        stack.set(0, 500);
        stack.add(1, 500);
        System.out.println(stack.peek());
        System.out.println(stack);
        
    }
}
