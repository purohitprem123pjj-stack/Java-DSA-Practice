import java.util.Scanner;
public class sleepmethod {
    public static void main(String args [])  {
        System.out.println("Enter a no.");
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        for (int i=0;i<=n;i++){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            System.out.println(i);
        }
    }
}
