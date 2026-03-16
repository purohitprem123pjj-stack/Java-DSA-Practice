package DSA;
import java.util.Scanner;
public class deletion_2_array {
    static int arr[] = new int[50];
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enetr the size of an Array: ");
        int size= sc.nextInt();
        System.out.println("Enetr th elements of an Array: ");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int newarr[]= new int [size-1];
        for(int i=0;i<size;i++){
            newarr[i]=arr[i+1];
        }
        System.out.println("Printing the values of New Deletion Array");
        for(int i=0;i<size;i++){
            System.out.println(newarr[i]);
        }
    }
}
