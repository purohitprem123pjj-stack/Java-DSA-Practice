import java.util.Scanner;
public class Q4{
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        int arr[]= new int [10];
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter the height of tree: ");
            arr[i]=sc.nextInt();
        }
        System.out.println("These are the Height of the 10 trees in meters::: ");
        int sum=0;
        float avg ;
        for( int i=0; i<arr.length;i++){
            System.out.println(arr[i]);
            sum= sum +arr[i];
        }
        avg=sum/10;
        System.out.println("the sum of the height of the trees are:"+sum);
        System.out.println("the average height of the trees are:"+avg);
    }
}
