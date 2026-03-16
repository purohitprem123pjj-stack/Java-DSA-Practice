import java.util.Scanner;
public class Question_1_age {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int age;
        int arr[]=new int [5];
        try{for(  int i=0; i<5;i++){
            System.out.println("Enetr the age of the "+i+" person: ");
            arr[i]=sc.nextInt();
        }} catch (Exception e) {
            System.out.println(" ");
        }
        for ( int p=0;p<arr.length;p++){
            System.out.println(arr[p]);
        }
    }
}
