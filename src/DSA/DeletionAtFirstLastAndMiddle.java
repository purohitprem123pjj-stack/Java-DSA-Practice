package DSA;

import java.util.Scanner;

public class DeletionAtFirstLastAndMiddle {
class Node{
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
    Scanner sc = new Scanner(System.in);
    do{
        System.out.print("Enter Data: ");
        data= sc.nextInt();
        Node new_node = new Node(data);
        if(Head==null){
            Head=new_node;
        }
        else {
            Node temp=Head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=new_node;
        }
        System.out.print("Want to add more data?? Enter 1: ");
        choice=sc.nextInt();
    }while(choice==1);
}


public void deletion(){
    Scanner sc = new Scanner(System.in);
    int index;
    if(Head==null){
        System.out.println("LinkedList is Empty");
    }
    if(Head.next==null){
        Head=null;
    }
//    Node temp1=Head;
//    temp1=temp1.next;
//    Head=temp1;
//    Node seclast=Head;
//    Node last=seclast.next;
//    while(last.next!=null){
//        last=last.next;
//       seclast=seclast.next;
//    }
//   seclast.next=null;
    Node seclast=Head;
    Node last=seclast.next;
    System.out.print("Enter the index you want to delete: ");
    index=sc.nextInt();
    for(int i=0; i<(index-1);i++){
        last=last.next;
        seclast=seclast.next;
    }
    seclast.next=last.next;
}
public void traversing(){
     Node temp=Head;
     while(temp!=null){
         System.out.print(temp.data+"->");
         temp=temp.next;
     }
    System.out.println("Null");
    }
    public static void main(String args[]){
    DeletionAtFirstLastAndMiddle dl = new DeletionAtFirstLastAndMiddle();
    dl.creation();
    dl.deletion();
    dl.traversing();
    }
}
