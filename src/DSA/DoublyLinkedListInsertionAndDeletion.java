package DSA;
import java.util.Scanner;
public class DoublyLinkedListInsertionAndDeletion {
    static class Node{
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
        int data,choice,sw,position;
        Scanner sc = new Scanner(System.in);
        do{
            System.out.print("Enter Data: ");
            data=sc.nextInt();
            Node new_node = new Node(data);
            if(Head==null){
                Head=new_node;
            }
            else{
                System.out.print("Press 1 if you want to add data at first------ Presss 2 if u want add data at last-----Press 3 if you want to add data at middle: ");
                sw=sc.nextInt();
                switch(sw){
                    case 1:
                        new_node.next=Head;
                        Head.prev=new_node;
                        Head=new_node;
                        break;

                    case 2:
                        Node temp = Head;
                        while(temp.next!=null){
                            temp=temp.next;
                        }
                        temp.next=new_node;
                        new_node.prev=temp;
                        break;
                    case 3:
                        Node temp1=Head;
                        System.out.print("Enter the position at which u want to add data: ");
                        position=sc.nextInt();
                        for (int i=1;i<position-1;i++){
                            temp1=temp1.next;
                        }
                        new_node.next=temp1.next;
                        if(temp1.next!=null){
                            temp1.next.prev=new_node;
                        }
                        new_node.prev=temp1;
                        temp1.next=new_node;
                        break;
                }

            }System.out.print("Want to add more data???? ENTER 1 for YESSSS: ");
            choice=sc.nextInt();
        }while(choice==1);
    }



    public void traversing2(){
        Node temp=Head;
        System.out.println("traversing before deletion: ");
        while(temp!=null){
            System.out.print(temp.data+"<->");
            temp=temp.next;
        }
        System.out.println("null");
    }



    public void deletion(){
        int data,choice,sw,position;
        Scanner sc = new Scanner(System.in);
        System.out.print("Want to delete data at First ??? press 1---- Want to delet eat last press 2----- Want to delete data at specific position Enetr 3: ");
        sw=sc.nextInt();
        switch(sw){
            case 1:
                Head=Head.next;
                Head.prev=null;
                break;

            case 2:
                Node temp1 = Head;
                Node temp2=temp1.next;

                while(temp2.next!=null){
                    temp2=temp2.next;
                    temp1=temp1.next;
                }
                temp1.next=null;
                break;

            case 3:
                Node temp=Head;
                System.out.print("Enter the position at which u want to delete the data: ");
                position=sc.nextInt();
                for (int i=0;i<position-1;i++){
                    temp=temp.next;
                }
                temp.prev.next=temp.next;
                temp.next.prev=temp.prev;
                break;
        }

    }


    public void traversing1(){
        Node temp=Head;
        System.out.println("traversing After  deletion: ");
        while(temp!=null){
            System.out.print(temp.data+"<->");
            temp=temp.next;
        }
        System.out.println("null");
    }



    public static void main(String args[]){
        DoublyLinkedListInsertionAndDeletion dl = new DoublyLinkedListInsertionAndDeletion();
        dl.creation();
        dl.traversing2();
        dl.deletion();
        dl.traversing1();
    }
}
