public class LinkedListUsingMethods {
    int size;
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    Node Head=null;

    public void atfirst(int data){
        size++;
        Node new_node= new Node(data);
        if(Head==null){
            Head=new_node;
            return;
        }
        new_node.next=Head;
        Head=new_node;
    }

    public void atLast(int data){
        size++;
        Node new_node= new Node(data);
        if(Head==null){
            Head=new_node;
            return;
        }
        Node temp=Head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=new_node;

    }

    public void deletefirst(){
        size--;
        if(Head==null){
            System.out.println("Deletion at frst is not possible");
            return;
        }
        Head=Head.next;
    }


    public void deleteLast(){
        size--;
        if(Head==null){
            System.out.println("Deletion at frst is not possible");
            return;
        }
        Node last=Head.next;
        Node SecondLast=Head;
        while(last.next!=null){
            last=last.next;
            SecondLast=SecondLast.next;
        }
        SecondLast.next=null;
    }

    public void printllm(){
        Node temp=Head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null"+"  The size of the data is "+size);
    }

    public static void main(String args[]){
        LinkedListUsingMethods llm =new LinkedListUsingMethods();
        llm.atfirst(10);
        llm.atfirst(20);
        llm.atfirst(30);
        llm.printllm();
        llm.atLast(100);
        llm.atLast(200);
        llm.atLast(300);
        llm.printllm();
        llm.deletefirst();
        llm.printllm();
        llm.deleteLast();
        llm.printllm();
    }
}