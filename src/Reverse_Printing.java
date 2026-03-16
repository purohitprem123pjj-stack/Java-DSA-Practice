import java.util.Scanner;
public class Reverse_Printing {
    public static void main(String args[]){
        int arr[]=new int [59];
        Scanner sc= new Scanner(System.in);
        System.out.print("Enetr the size of an Array: ");
        int size= sc.nextInt();
        System.out.println("Enetr th elements of an Array: ");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Printing the values of New Deletion Array");
        for(int i=size-1;i>=0;i--){
            System.out.println(arr[i]);
        }
    }
}
