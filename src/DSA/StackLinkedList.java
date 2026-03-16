package DSA;
import java.util.Scanner;
import java.util.Stack;

public class StackLinkedList {
     static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    static class Stack{
        Node Head=null;
        Scanner sc= new Scanner(System.in);
        public void push(){
            int data,choice;

           do{
               System.out.print("Enter Data: ");
               data=sc.nextInt();
               Node new_node=new Node(data);
               if (Head == null) {
                   Head= new_node;
               }
               else{
                   new_node.next=Head;
                   Head=new_node;
               }
               System.out.print("Want to add more Data in Stack???? Enter 1: ");
               choice=sc.nextInt();
           }while(choice==1);
        }

        public void pop(){
            if (Head == null) {
                System.out.println("stack is empty");
            }
            else{
                System.out.println("poped data: "+ Head.data);
                Head=Head.next;
            }
        }

        public void peek(){
            if (Head == null) {
                System.out.println("stack is empty");
            }
            else{
                Node temp1=Head;
                System.out.println("Data at peek :"+temp1.data);
            }
        }


        public void traversing(){
            Node temp2=Head;
            System.out.println("Displaying whole Stack Linked List: ");
            while(temp2!=null){
                System.out.print(temp2.data+"->");
                temp2=temp2.next;
            }
            System.out.println("null");
        }


        public static void main(String args[]){
            Stack sll = new Stack();
            sll.push();
            sll.pop();
            sll.peek();
            sll.traversing();
        }
    }
}
