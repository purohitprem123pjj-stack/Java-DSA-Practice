package DSA;
import java.util.Scanner;
public class ArrayInsertionLast {
    public static void main(String args[]){
        int arr[] = new int [50];
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array: ");
        int size= sc.nextInt();

        System.out.println("Enter the elements  of an Array: ");
        for(int i=0;i<size;i++){
            arr[i]= sc.nextInt();
        }
        arr[size]=244;
        System.out.println("This are the elemnts of an new array: ");
        for(int i=0;i<=size;i++){
            System.out.println(arr[i]);
        }
    }
}
