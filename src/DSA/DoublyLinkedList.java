package DSA;
import java.util.Scanner;

public class DoublyLinkedList {
    class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    Node Head=null;

    public void creation(){
        int data,choice;
        Scanner sc =new Scanner(System.in);
        do{
            System.out.print("Enter data: ");
            data=sc.nextInt();
            Node new_node =new Node(data);
            if(Head==null){
                Head=new_node;
            }
            else{
                Node temp= Head;
                while(temp.next!=null){
                    temp=temp.next;
                }
                temp.next=new_node;
                new_node.prev=temp;
            }
            System.out.print("Want to add more data?? Enter 1 : ");
            choice=sc.nextInt();
        }while(choice==1);
    }


    public void traversing() {
        Node temp = Head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public static void main(String args[]){
        DoublyLinkedList dl = new DoublyLinkedList();
        dl.creation();
        dl.traversing();
    }
}
