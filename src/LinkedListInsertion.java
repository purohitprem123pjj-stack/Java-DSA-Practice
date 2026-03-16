import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
public class LinkedListInsertion {
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
        Node Head=null;
        Node Tail=null;


        public void creation() {
            int data, Choice = 0;
            Scanner sc = new Scanner(System.in);
            do {
                System.out.print("Enter Data: ");
                data = sc.nextInt();
                Node new_node = new Node(data);
                if (Head == null) {
                    Head =Tail= new_node;
                } else {
                    Tail.next=new_node;
                    Tail= new_node;
                    }
                System.out.print("Want to add  more data??? Enter 1");
                Choice = sc.nextInt();
            }while (Choice == 1) ;
        }


            public void traversing(){
                Node temp=Head;
                if(Head==null){
                    System.out.println("LINKEDlIST Not Exeist");
                }
               else {
                    while (temp != null) {
                        System.out.print(temp.data + "->");
                        temp = temp.next;
                    }
                    System.out.println("Null");
                }
            }

public static void main(String args[]){
            LinkedListInsertion ll = new LinkedListInsertion();
            ll.creation();
            ll.traversing();
}
        }


