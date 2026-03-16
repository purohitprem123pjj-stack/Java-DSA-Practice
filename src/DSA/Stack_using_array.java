package DSA;
import java.util.*;


public class Stack_using_array {
static class Stackbasic{
       int top=-1;
       int size=4;
       int arr[]=new int[size];

public void push(){
        int i;
            if(top == size-1){
                System.out.println("overflow");
            }
            else{
                Scanner sc= new Scanner(System.in);
                top=top+1;
                System.out.print("Enter data: ");
                i=sc.nextInt();
                arr[top]=i;
                System.out.println("item inserted");
            }
        }


public void pop(){
            if(top == -1){
                System.out.println("underflow");
            }
            else{
                System.out.println("element deleted: "+arr[top]);
                top=top-1;

            }
    }


public void peek(){
        if(top == -1){
            System.out.println("underflow");
        }
        System.out.println(arr[top]);
    }


public void count(){
        if(top == -1){
            System.out.println("underflow");
        }
        System.out.print("The number of the elements in stack are: ");
        System.out.println(top+1);
    }


public void display(){
    if(top == -1){
        System.out.println("Cannot display: ");
    }
    System.out.println("Displaying stack: ");
    for(int i=top;i>=0;i--){
        System.out.println(arr[i]);
    }
}


    boolean isEmpty(){
        if(top == -1){
            System.out.println("Stack isEmpty");
            return true;
        }

        else{
            System.out.println("is not empty");
            return false;
        }

    }
}


    public static void main(String args[]){
    int p,sw;
    Stackbasic s = new Stackbasic();
do{
    Scanner sc= new Scanner (System.in);
    System.out.println("Enetr 1 to push: ");
    System.out.println("Enetr 2 for pop: ");
    System.out.println("Enetr 3 to peek: ");
    System.out.println("Enetr 4 to exit: ");
    System.out.println("Enetr 5 to count: ");
    System.out.println("Enetr 6 to check if empty: ");
    System.out.println("Enetr 7 to Display: ");
    sw=sc.nextInt();
    switch(sw){
        case 1:
            s.push();
            break;

        case 2:
            s.pop();
            break;

        case 3:
            s.peek();
            break;

        case 4:
            System.exit(0);
            break;

        case 5:
            s.count();
            break;

        case 6:
            s.isEmpty();
            break;

        case 7:
            s.display();
            break;

        default:
            System.out.println("Invalid Option Read Properly");
    }
    System.out.print("Want to do that same stuff again enter 24: ");
    p=sc.nextInt();
}while(p == 24);
}

}
