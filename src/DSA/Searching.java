package DSA;

import java.util.Scanner;
public class Searching {
    //   NORMAL SEARCH
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
//        int arr[]={1,2,3,4,5};
//        System.out.println("Enter the Item u want to search:: ");
//        int item=sc.nextInt();
//
//        for(int i=0;i<arr.length;i++){
//            if(arr[i] == item){
//                System.out.println("Item recieved at index "+i );
//            }
//        }
//
//    }

//
//    LINER SEARCH
//
//    public static void main(String args[]){
//        Scanner sc =new Scanner(System.in);
//        int arr[]={1,2,3,4,5};
//        System.out.println("Enter the Item u want to search:: ");
//        int item=sc.nextInt();
//
//        for(int i=0;i<arr.length;i++){
//            if(arr[i] == item){
//                System.out.println("Item received at index "+i );
//                return;
//            }
//            else{
//                System.out.println("Item dosen't exist::::");
//            }
//        }
//
//    }

//   BINARY SEARCH

        int arr[] = {1, 2, 3, 4, 5, 6, 7};
        int bigg =0;
        int endd=arr.length-1;
        int midd=(bigg+endd)/2;

        System.out.println("Enetr the key u want to search!!! ");
        int key =sc.nextInt();

        for(int i=0;i<arr.length;i++){
            if(arr[midd] == key){
                System.out.println("key recieved at index "+ midd);
                return;
            }
            else if (arr[midd] > key) {
                bigg=midd+1;

            }
            else if (arr[midd] < key) {
                endd=midd-1;
            }
            else{
                System.out.println("Error check the key !!");
            }
        }

    }
}

