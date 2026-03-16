import java.util.Scanner;
public class Question_3_height_trees {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
      int arr[]= new int [10];
      for(int i=0;i<arr.length;i++){
          System.out.println("Enter the height of tree: ");
          arr[i]=sc.nextInt();
      }
        System.out.println("These are the Height of the 10 trees in meters::: ");
      for( int i=0; i<arr.length;i++){
          System.out.println(arr[i]);
      }
    }
}
