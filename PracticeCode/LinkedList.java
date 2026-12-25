package demo;
class Linked{
    int val;
    Linked next;
}
public class LinkedList {
    public static void display(Linked head){
        if(head == null) return ;
        display(head.next);
        System.out.println(" ->"+head.val);
    }
    public static int get(Linked head ,int idx){
        Linked temp = head;
        for(int i =0 ;i< idx;i++){
            temp = temp.next;
        }
        return temp.val;
    }
    public static void main(String[] args) {
        Linked a = new Linked();
        Linked b = new Linked();
        Linked c = new  Linked();
        a.val =10;
        b.val = 20;
        c.val = 30;
        a.next = b;
        b.next = c;
        
        System.out.println(a.val);
        System.out.println(b.next);
        System.out.println(a.next.next.next);
        display(a);
        System.out.println(" "+ get(a, 2));
    }
}
