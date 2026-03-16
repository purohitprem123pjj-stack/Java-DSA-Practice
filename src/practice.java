import java.util.Scanner;
public class practice {
    public static void main(String args[]){
        int arr []= new int[50];
        System.out.println("Enter the size of an Array: " );
  Scanner sc= new Scanner(System.in);
  int size =sc.nextInt();
        System.out.println("Eneter the eleemnets of an Array: ");
  for( int i=0;i<size;i++){
      arr[i]=sc.nextInt();
  }
  for(int i=0;i<size-1;i++){
      arr[i]=arr[i+1];
  }
  size--;
  for(int i=0;i<size;i++){
      System.out.println(arr[i]);
  }
    }
}
