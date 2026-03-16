import java.util.Scanner;
public class Scannmethod {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter weight in milligrams: ");
       float milli = sc.nextFloat();
        float gram = milli/100;
        System.out.println("Weight in grams is : "+ gram);
        float kilogm = (gram/1000);
        System.out.println("Weight in kilograms is"+ kilogm);
    }
}
