package DSA;

import java.util.*;

public class RevisedQueuePracticeUsingLL {
    class Node {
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
        int data, choice;
        Scanner sc= new Scanner(System.in);
        do{
            System.out.print("Enter data: ");
            data=sc.nextInt();
            Node new_node=new Node(data);

            if(rear == null && front == null){
                rear=new_node;
                front=new_node;
            }
            else{
                Node temp=front;
                while(temp.next!=null){
                    temp=temp.next;
                }
                temp.next=new_node;
                rear=temp.next;
            }
            System.out.print("Enter 1 if u want to add data: ");
            choice=sc.nextInt();
        }while(choice == 1);
    }

    public void traversing(){
        Node temp=front;
        while(temp!=null){
            System.out.println(" "+temp.data);
            System.out.println("_|_");
            temp=temp.next;
        }
        System.out.println("null");
    }


    public static void main(String args[]){
        RevisedQueuePracticeUsingLL qp=new RevisedQueuePracticeUsingLL();
        qp.enqueue();
        qp.traversing();

    }
}