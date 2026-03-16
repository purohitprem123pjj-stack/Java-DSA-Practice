package CORE;

public class SumOfNnumbersRecurr1 {
     static int printSum(int n, int sum){
        if(n == 0){
            return sum;
        }
        sum=sum+n;
       return printSum(--n,sum);
    }

    public static void main(String args[]){
        int n=5;
        int sum=0;
        System.out.println(printSum(n,sum));
    }
}
