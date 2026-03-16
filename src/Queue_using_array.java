import java.util.Scanner;

public class Queue_using_array {
    static class Queuebasic{
       int front=-1;
       int rear=-1;
       int size=4;
       int arr[]=new int[size];


        public void enqueue(){
            Scanner sc= new Scanner(System.in);
            int i;
            if(rear==-1 && front==-1){
                System.out.println("underflow");
                front++;
                rear++;
            }
            else{
                if(rear==0){
                    System.out.print("Enter the element in the rear: ");
                    i=sc.nextInt();
                    arr[rear]=i;
                }else{
                    rear=rear +1;
                    System.out.print("Enter the element in the rear: ");
                    i=sc.nextInt();
                    arr[rear]=i;
                }

            }
        }


        public void dequeue(){
            if(front== -1|| front>rear){
                System.out.println("Queue is empty!!");
            }
            else{
                System.out.print("Deleted element is: "+arr[front]);
                front++;
            }
        }

        public void display(){
            if(front== -1|| front>rear){
                System.out.println("Queue is empty!!");
            }
            System.out.println("printing elemments of the queue: ");
            for(int i=front;i<=rear;i++){
                System.out.println(arr[i]);
            }
        }

        public void peek(){
            if(front== -1|| front>rear){
                System.out.println("underflow");
            }
            System.out.print("The element at the peek is: "+arr[front]);
        }

        public void count(){
            if(front== -1|| front>rear){
                System.out.println("underflow");
            }
            System.out.print("The number of the elements in Queue are: ");
            System.out.println(rear+1);
        }

        boolean isEmpty(){
            if(front== -1|| front>rear){
                System.out.println("Queue isEmpty");
                return true;
            }

            else{
                System.out.println("is not empty");
                return false;
            }

        }

        public static void main(String args[]){
            int p,sw;
            Queuebasic q= new Queuebasic();
            do{
                Scanner sc= new Scanner (System.in);
                System.out.println("Enetr 1 to enqueue: ");
                System.out.println("Enetr 2 for display: ");
                System.out.println("Enetr 3 for dequeue: ");
                System.out.println("Enetr 4 to get element at the peek: ");
                System.out.println("Enetr 5 to count the elements in the dequeue: ");
                System.out.println("Enetr 6 to check if queue is Empty: ");
                sw=sc.nextInt();
                switch(sw){
                    case 1:
                        q.enqueue();
                        break;

                    case 2:
                        q.display();
                        break;

                    case 3:
                        q.dequeue();
                        break;

                    case 4:
                        q.peek();
                        break;

                    case 5:
                        q.count();
                        break;

                    case 6:
                        q.isEmpty();
                        break;

                }
                System.out.print("Want to do that same stuff again enter 0: ");
                p=sc.nextInt();
            }while(p == 0);
        }

        }
    }

