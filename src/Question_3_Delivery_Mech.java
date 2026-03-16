import java.util.*;
class CustomerOrder{
    String OrderId;
    String CustomerName;
    int OrderDate;
    public void setOrderDetails(){
        System.out.println("The Order Id of the Customer is :"+OrderId);
        System.out.println("The Name of the Customer is :"+CustomerName);
        System.out.println("The Date of the Order is :"+OrderDate);

    }
}
class OnlineOrder extends CustomerOrder{
    String address;
    int Tracking_numb;
    int distInKilom;
    int totaltime;

    public void orderinfo(){
        totaltime= 4 * distInKilom;
        System.out.println("The adress of the customer  is: "+address);
        System.out.println("The tracking numb is: "+Tracking_numb);
        System.out.println("The Distance in kiloMeter  is: "+distInKilom);
        System.out.println("The Delivery Boy takes 4 min to cover 1 kilo meter");
        System.out.println("The expected time of delivery is: "+ totaltime);
    }
    public void trackingSystem(){
        System.out.print("Remaing Time for delivery is:");
        for (int i = distInKilom; i >= 0; i--) {
            try {
                Thread.sleep(4000);
            }catch(Exception e){
                System.out.println(e);
            }
            System.out.println("Distance remaning: " + i+"km");
        }

    }}

public  class Question_3_Delivery_Mech {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        OnlineOrder c1= new OnlineOrder();
        c1.OrderId="pj123";
        c1.CustomerName="Prem Purohit";
        c1.OrderDate=5072025;
        c1.address="random adreess";
        c1.Tracking_numb=24130;
        c1.distInKilom=12;
        c1.setOrderDetails();
        c1.orderinfo();
        c1.trackingSystem();


    }
}
