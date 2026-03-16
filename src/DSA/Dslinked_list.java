package DSA;
import java.util.Scanner;
public class Dslinked_list {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node Head;

    public void creation() {
        int data, choice;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Enter Data: ");
            data = sc.nextInt();
            Node new_node = new Node(data);
            if (Head == null) {
                Head = new_node;
            } else {Node temp=Head;
                while(temp.next!=null){
                    temp=temp.next;
                }
                temp.next = new_node;
            }
            System.out.print("Want to add Data??? Enter 1: ");
            choice = sc.nextInt();
        } while (choice == 1);
    }

    public void traversing() {
        Node temp = Head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print("Null");
    }


    public static void main (String args[]){
        Dslinked_list ll=new Dslinked_list();
        ll.creation();
        ll.traversing();
    }}

