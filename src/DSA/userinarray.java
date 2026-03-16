package DSA;

import java.util.Scanner;
public class userinarray {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array");
        int size=sc.nextInt();
        int arr[]=new int [size];
        for(int i=0;i<size;i++){
            System.out.println("Enter the "+ i+" element of an array");
           arr[i]=sc.nextInt();
        }
        for( int i=0;i<size;i++){
            System.out.println(arr[i]);
        }

    }
}
