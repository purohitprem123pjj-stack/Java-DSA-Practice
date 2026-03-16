package CORE;

public class nthTerm {
    static int PrintNthTerm(int a1, int a2, int n){
        return ((a1)+(n-1)*(a2-a1));
    }

    public static void main(String args[]){
        int a1=2, a2=4;
        int n=6;
        System.out.println(PrintNthTerm(a1,a2,n));
    }
}
