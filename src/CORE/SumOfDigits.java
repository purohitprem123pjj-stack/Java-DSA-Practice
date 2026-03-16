package CORE;

public class SumOfDigits {
    static int PrintSum(int n){
        if(n==0){
            return 0;
        }
        return (n%10) + PrintSum(n/10);
    }

    public static void main(String args[]){
        System.out.println(PrintSum(12345));
        
    }
}
