package Collection.StackDataStructure;

class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}

class MyStack{
    Node head;
    int size;

    void push(int val){
        Node temp = new Node(val);
        if(size == 0) {
            head = temp;
        }
        else{
            temp.next = head;
            head = temp;
        }
        size++;
        
    }

    int pop() throws Exception{
        if(size == 0){
            throw new Exception("Stack overflow Error !");
        }
        int val = head.val;
        head = head.next;
        size--;
        return val;
    }

    int peek() throws Exception{
        if(size == 0){
            throw new Exception("Stack overflow Error !");
        }
        return head.val;
    }

    void display(){
        Node temp = head;
        if(head == null){
            System.out.println("Stack is Empty.");
            return ;
        }
        while (temp != null) {
            System.out.print(temp.val+" ->");
            temp = temp.next;
        }
    }


    int size(){
        return size;
    }

}
public class StackImpementation {
    public void main(String[] args) throws Exception{
        MyStack stack = new MyStack();
        // System.out.println(stack.pop()); //Stack overflow Error !
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.push(60);
        stack.display();
        System.out.println();
        System.out.println("Peak : "+stack.peek());
        System.out.println("Size : "+stack.size());
        System.out.println("pop element : "+stack.pop());
        System.out.println("pop element : "+stack.pop());
        stack.display();
    }
}
