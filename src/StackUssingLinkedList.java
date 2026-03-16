public class StackUssingLinkedList {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    Node top=null;

    public void push(int data){
        Node new_node = new Node(data);
        if(top == null){
            top=new_node;
            return;
        }
        new_node.next=top;
        top=new_node;
    }

    public void pop(){
        if(top == null){
            System.out.println("Stack Does not exist!!");
            return;
        }
        System.out.println("popped data :"+ top.data);
        top=top.next;
    }

    public void peek(){
        Node temp=top;
        if(top == null){
            System.out.println("Stack does not exist!!");
            return;
        }
        System.out.println("the value at peek is: "+temp.data);
    }

    boolean isEmpty() {
        if (top == null) {
            System.out.println("Stack is Empty");
            return true;
        } else {
            System.out.println("Stack is not empty");
            return false;
        }
    }

    public void display(){
        Node temp =top;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }


    public static void main(String args[]){
        StackUssingLinkedList sl = new StackUssingLinkedList();
        sl.push(10);
        sl.push(20);
        sl.push(30);
        sl.push(40);
        sl.display();
        sl.peek();
        sl.pop();
        sl.display();
        sl.peek();
        sl.isEmpty();
    }

}
