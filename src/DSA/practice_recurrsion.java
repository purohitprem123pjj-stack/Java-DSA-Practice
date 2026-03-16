package DSA;

public class practice_recurrsion {
    public static void printsum(int i, int n, int sum){
        if(i==n){
            sum+=i;
            System.out.println(sum);
            return;
        }
        sum=sum+i;
        printsum(i+1,n,sum);
    }
    public static void main(String args[]){
        int i=1;
        int sum=0;
        int n=5;
        printsum(i,n,sum);
    }
}
