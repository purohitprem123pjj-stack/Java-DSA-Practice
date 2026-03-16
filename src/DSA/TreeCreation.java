package DSA;

import java.util.Scanner;
public class TreeCreation {
    static class Node{
        int data;
        Node left,right;

        Node (int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

    static Node creation() {
        int data;
        Scanner sc = new Scanner(System.in);
        Node root = null;

        System.out.print("Enter data: ");
        data = sc.nextInt();
        root = new Node(data);

        if (data == -1) {
            return null;
        }

        System.out.println("Enter Left child of the ROOT :"+ data);
        root.left=creation();
        System.out.println("Enter Right child of the ROOT: "+ data);
        root.right=creation();

        return root;

    }

    public static void main(String args[]){
        Node root=creation();
    }
}
