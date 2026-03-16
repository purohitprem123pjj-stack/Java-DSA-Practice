package CORE;

public class ReverseNum {
    static int Numrev(int n){
        int rev=0;
        while(n>0){
            rev =rev*10 + n%10;
            n/=10;
        }
        return rev;
    }

    public static void main(String args[]){
        System.out.println(Numrev(1234));

    }
}
