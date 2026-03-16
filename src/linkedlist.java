import java.util.Scanner;
public class linkedlist {

    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    Node Head=null;

    public void craetion(){
        int data ,choice;
        Scanner sc= new Scanner(System.in);
        do{
            System.out.print("Eneter data: ");
            data=sc.nextInt();
            Node new_node =new Node(data);
            if(Head==null){
                Head=new_node;
            }else{
                new_node.next=Head;
                Head=new_node;
            }
        System.out.println("Do  u  want  to addd  more  Data?  if yes Eneter 1: ");
        choice=sc.nextInt();
        }
        while(choice==1);
    }

    public void traversing(){
        Node traver =Head;
        System.out.println("Showing elements of the ll: ");
        while(traver!=null){
            System.out.println(traver.data);
            traver=traver.next;
        }
    }

    public static void main(String aregs[]){
        linkedlist ll= new linkedlist();
        ll.craetion();
        ll.traversing();
    }
    }

