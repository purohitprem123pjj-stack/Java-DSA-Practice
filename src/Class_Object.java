// Creating th e class of name Prem
class Prem{
    // creating the method named sum and return type as int with a & b as parameters
    public int sum(int a, int b){
        // returning the sum of a &b
        return a+b;
    }
}
// creating public class
public class Class_Object {
    public static void main(String args[]){
        // creating object
        Prem prem = new Prem();
        //creating new int variable " c" to store the return value of sum method
        //calling the method using object
        int c= prem.sum(5,6);
        //printing the value of c =a+b
        System.out.println(c);
    }
}
