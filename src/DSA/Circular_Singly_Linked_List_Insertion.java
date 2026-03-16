package DSA;
import java.util.Scanner;
public class Circular_Singly_Linked_List_Insertion {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    Node Head=null;

    public void creation(){
        int data,choice;
        Scanner sc= new Scanner(System.in);
        do{
            System.out.print("Enter data: ");
            data=sc.nextInt();
            Node new_node=new Node(data);

            if(Head==null){
                Head=new_node;
                Head.next=Head;
            }
            else{
                Node temp=Head;
                while(temp.next!=Head){
                    temp=temp.next;
                }
                temp.next=new_node;
                new_node.next=Head;
            }

            System.out.print("Want to add more data?? Enter 1: ");
            choice=sc.nextInt();
        }while(choice == 1);
    }

    public void traversing(){
        Node temp=Head;
        do {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }while(temp.next!=Head.next);
    }

    public static void main(String args[]){
        Circular_Singly_Linked_List_Insertion cl=new Circular_Singly_Linked_List_Insertion();
        cl.creation();
        cl.traversing();
    }
}
