package DSA;
import java.util.Scanner;
public class UserInMultArray {
    public static void main(String args[]){
//        int [][]arr={{4,6},{6,4},{7,8}};
//       for( int i=0; i<arr.length;i++){
//           for(int j=0;j<arr[i].length; j++){
//               System.out.print(arr[i][j]+" ");
//           }
//           System.out.println();
//       }
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter th esize of a Row: ");
        int size1=sc.nextInt();
        System.out.print("Enter th esize of a Coloumn: ");
        int size2=sc.nextInt();
        int arr[][]= new int [size1][size2];
        System.out.println("Enter th eelement sfor i and j: ");
        for(int i=0;i<size1;i++){
            for(int j=0;j<size2;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("pritning the Matrix:");
        for( int i=0; i<arr.length;i++){
           for(int j=0;j<arr[i].length; j++){
               System.out.print(arr[i][j]+" ");
           }
           System.out.println();
       }
    }
}
