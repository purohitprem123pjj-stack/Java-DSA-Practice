package DSA;
import java.util.Scanner;
public class ArrayInsertion {
    public static void main(String args[]){
        int arr[]=new int[50];
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the size of an array: ");
        int size= sc.nextInt();
        System.out.println("Enter the  elements of an array: ");
        for( int i=0; i<size;i++){
             arr[i]=sc.nextInt();
        }
        for (int i=size;i>=0;i--){
           arr[i+1]=arr[i];
        }
        arr[0]=3;
        size++;
        System.out.println("This are the elements of an array: ");
        for(int i=0;i<size;i++){
            System.out.println(arr[i]);
        }
    }
}
