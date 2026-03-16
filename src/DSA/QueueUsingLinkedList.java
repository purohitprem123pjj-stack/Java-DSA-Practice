package DSA;
import java.util.Scanner;

public class QueueUsingLinkedList {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    Node rear=null;
    Node front=null;


    public void enqueue(){
        int data,choice;
        Scanner sc = new Scanner(System.in);
        do{
            System.out.print("Enter data: ");
            data=sc.nextInt();

            Node new_node = new Node(data);

            if(rear == null && front == null){
                front=new_node;
                rear=new_node;
            }
            else{
                while(rear.next!=null){
                    rear=rear.next;
                }
                rear.next=new_node;
            }
            System.out.print("Want to add more data??? Enter 1: ");
            choice=sc.nextInt();
        }while(choice==1);
    }

    public void dequeue(){
        if(front==null && rear == null){
            System.out.println("Queue is empty!!! ");
            return;
        }

        System.out.println("removed element: "+front.data);
        front=front.next;
        System.out.println(" ");

    }


    public void traversing(){
        if(front==null && rear == null){
            System.out.println("Queue is empty!!! ");
            return;
        }


        Node temp=front;
        while(temp!=null){
            System.out.println(" "+temp.data);
            System.out.println("_|_");
            temp=temp.next;
        }
        System.out.println("null");
        System.out.println(" ");
    }


    public static void main(String args[]){
        QueueUsingLinkedList ql= new QueueUsingLinkedList();
        ql.enqueue();
        ql.traversing();
        ql.dequeue();
        ql.traversing();
    }
}
