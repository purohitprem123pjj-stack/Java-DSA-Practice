package CORE;

public class Formula_Closest_Number {
    static int Closest(int n, int m){
        int q= n/m;
        int n1= q*m;
        int n2= (m*n) > 0 ? (m*(q+1)) : (m*(q-1));

        if(Math.abs(n1) > Math.abs(n2)){
            return n2;
        }
        else{
            return n1;
        }

    }

    public static void main(String args[]){
        int n=15, m=4;
        System.out.println(Closest(n,m));
    }
}
