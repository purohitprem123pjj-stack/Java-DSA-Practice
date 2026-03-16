package CORE;

public class OppositeFaceOfDice {
    static int PrintOpposite(int n){
        int answer= 7-n;
        return answer;
    }

    public static void main(String args[]){
        int n=4;
        System.out.println(PrintOpposite(n));
    }
}
