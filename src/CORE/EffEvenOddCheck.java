package CORE;

public class EffEvenOddCheck {
    public static boolean isEven(int n){
      if((n&1) == 0){
          return true;
      }
      else{
          return false;
      }
    }

    public static void main(String args[]){
        boolean ans=EffEvenOddCheck.isEven(24);
        System.out.println(ans);
    }
}
