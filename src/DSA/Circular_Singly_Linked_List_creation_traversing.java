package DSA;
import java.util.Scanner;
public class Circular_Singly_Linked_List_creation_traversing {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    Node Head=null;


    public void craetion(){
        int data,choice;
        Scanner sc= new Scanner (System.in);
        do{
            System.out.print("Enter Data: ");
            data=sc.nextInt();
            Node new_node = new Node(data);
            if(Head == null){
                Head=new_node;
//                Head.next = Head;

            }
            else{
//                Node temp=Head;
//                while(temp.next!=Head){
//                    temp=temp.next;
//                }
//               temp.next= new_node;
//                new_node.next=Head;
                new_node.next=Head;
                Head=new_node;
            }
            System.out.print(" Want to add more data???? Enter 1 for YESSS: ");
            choice=sc.nextInt();
        }while(choice == 1);
        Node temp=Head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=Head;

    }


    public void traversiing(){
        Node temp=Head;
        do {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }while(temp!=Head);
    }


    public static void main(String args[]){
        Circular_Singly_Linked_List_creation_traversing cl= new Circular_Singly_Linked_List_creation_traversing();
        cl.craetion();
        cl.traversiing();
    }
}