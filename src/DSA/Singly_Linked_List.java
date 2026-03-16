package DSA;
import java.util.Scanner;

public class Singly_Linked_List {

    // Node class (inner static class)
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Head of the linked list
    Node head = null;

    // Method to create and insert nodes at the beginning
    public void creation() {
        Scanner sc = new Scanner(System.in);
        int data, choice;

        do {
            System.out.print("Enter data: ");
            data = sc.nextInt();
            Node new_node = new Node(data);


            // Insert at beginning
            if (head == null) {
                head = new_node;
            }
            else {
                head.next = new_node;
            }

            System.out.print("Do you want to add more data? If yes, press 1: ");
            choice = sc.nextInt();

        } while (choice == 1);
    }

    // Method to traverse and print the linked list
    public void traverse() {
        if (head == null) {
            System.out.println("Linked List does not exist.");
            return;
        }

        Node temp = head;
        System.out.println("The elements in the linked list are:");
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    // Main method
    public static void main(String[] args) {
        Singly_Linked_List sll = new Singly_Linked_List();
        sll.creation();  // Build the linked list
        sll.traverse();  // Display the linked list
    }
}
