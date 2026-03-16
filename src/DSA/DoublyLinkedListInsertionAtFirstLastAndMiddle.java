package DSA;

import java.util.Scanner;

public class DoublyLinkedListInsertionAtFirstLastAndMiddle {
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
        int data,Choice,position,m;
        Scanner sc = new Scanner(System.in);
        do{
            System.out.print("Enter Data: ");
            data=sc.nextInt();
            Node new_node= new Node(data);
            if(Head==null){
                Head=new_node;
            }
            else{
                System.out.print("Want to add data at first?? Enetr 1-- Want to add data at last??Enter 2--want to add data at middle?? Enter 3 ");
                m=sc.nextInt();
                switch(m){
                    case 1:
                        new_node.next=Head;
                        Head.prev=new_node;
                        Head=new_node;
                        break;

                    case 2:
                        Node temp=Head;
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
                        for (int i=0;i<position-1;i++){
                            temp1=temp1.next;
                        }
                        new_node.next=temp1.next;
                        temp1.next=new_node;
                        break;
                }
            }
            System.out.print("Want to add more data enter 1: ");
            Choice=sc.nextInt();
        }while(Choice==1);
    }
    public void traversing(){
        Node temp=Head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");

    }
    public static void main(String args[]){
        DoublyLinkedListInsertionAtFirstLastAndMiddle pp = new DoublyLinkedListInsertionAtFirstLastAndMiddle();
        pp.creation();
        pp.traversing();
    }
}
