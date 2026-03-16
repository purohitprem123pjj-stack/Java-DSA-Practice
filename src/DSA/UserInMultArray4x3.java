package DSA;

import java.util.Scanner;
public class UserInMultArray4x3 {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of  the Row: ");
        int size1=sc.nextInt();
        System.out.println("Enter the size of the Coloumn: ");
        int size2= sc.nextInt();
        int arr[][]= new int [size1][size2];
        System.out.println("Enter the Elements of an Array: ");
        for( int i=0;i<size1;i++){
            for(int j=0;j<size2;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println(" Printing the Matrix: ");
        for( int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
    }

    }
}
