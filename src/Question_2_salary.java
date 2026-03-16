import java.util.Scanner;
public class Question_2_salary {
    public static void main (String args[]){
        Scanner sc =new Scanner(System.in);
        int arr[] = new int[10];
        for(int i=0; i<arr.length;i++){
            System.out.println("Enter the Salary of "+i+" Employee");
            arr[i]=sc.nextInt();
        }
        System.out.println("THese are the Salaries of the 10 Employees working in an IT compamny");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
