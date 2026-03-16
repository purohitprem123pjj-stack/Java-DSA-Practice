//import java.util.Scanner;
//public class insertion_Practice {
//    //insertion of the last digit
//    public static void main(String args[]){
//        Scanner sc= new Scanner(System.in);
//        System.out.print("enter size of an Array: ");
//        int size=sc.nextInt();
//        int arr[]=new int[size];
//        System.out.println("Enter the element sof an Array: ");
//        for(int i=0; i<size; i++){
//            arr[i]=sc.nextInt();
//        }
//        int newarr[]= new int[size+1];
//        for( int i=0;i<size;i++){
//            newarr[i]=arr[i];
//        }
//        newarr[size]=122;
//        System.out.println("This are the elements of an Array: ");
//        for(int i=0;i<=size;i++){
//            System.out.println(newarr[i]);
//        }
//
//    }
//}

package DSA;
import java.util.Scanner;
public class insertion_Practice{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter th esize of an Array: ");
        int size=sc.nextInt();
        int arr[]= new int[size];
        System.out.println("Enter the elements of an array: ");
        for(int i=0;i<size;i++){
             arr[i]=sc.nextInt();
        }
        int newarr[]=new int[size+1];
        // this is the sifting of an Array
        for( int i=0;i<size;i++){
            newarr[i+1]=arr[i];
        }
        //this is the inserrtion of an Array at First Position
        newarr[0]=244;
        System.out.println("Printing th eelements of an NewArray: ");
        for(int i=0;i<=size;i++){
            System.out.println(newarr[i]);
        }
    }
}