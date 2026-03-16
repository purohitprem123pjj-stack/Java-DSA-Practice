package CORE;

public class EvenOddCheck {
    public static boolean isEven(int n){
        int rem=n%2;

        if(rem == 0){
            return true;
        }
        else{
            return false;
        }
    }

    public static void main(String args[]){
        boolean ans=EvenOddCheck.isEven(24);
        System.out.println(ans);
    }
}
